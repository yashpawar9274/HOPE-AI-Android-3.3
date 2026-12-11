package com.hope.desktop.platform

import com.hope.shared.device.CommandStatus
import com.hope.shared.device.DeviceAction
import com.hope.shared.device.DeviceCommand
import com.hope.shared.device.DeviceCommandResult
import com.sun.jna.Native
import com.sun.jna.win32.StdCallLibrary
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.io.IOException
import java.nio.file.Files
import java.nio.file.Path
import java.util.concurrent.TimeUnit

class WindowsNativeActionPort : WindowsActionPort {
    @Volatile
    var lastLocalOutput: String = ""
        private set

    override suspend fun execute(command: DeviceCommand): DeviceCommandResult =
        withContext(Dispatchers.IO) {
            if (!System.getProperty("os.name").startsWith("Windows", ignoreCase = true)) {
                return@withContext result(
                    command,
                    CommandStatus.UNSUPPORTED,
                    false,
                    "windows_platform_required"
                )
            }
            try {
                when (val action = command.action) {
                    is DeviceAction.OpenPermittedApp -> launchApp(command, action.appId)
                    is DeviceAction.FindPermittedFiles ->
                        searchFiles(command, action.rootId, action.query)
                    DeviceAction.LockDesktop -> lockDesktop(command)
                    DeviceAction.DisplayDesktopTaskStatus ->
                        result(
                            command,
                            CommandStatus.UNSUPPORTED,
                            false,
                            "desktop_task_sync_not_connected"
                        )
                    else -> result(
                        command,
                        CommandStatus.UNSUPPORTED,
                        false,
                        "windows_action_not_supported"
                    )
                }
            } catch (error: IOException) {
                result(
                    command,
                    CommandStatus.FAILED,
                    false,
                    "windows_io_failed",
                    error.message ?: "Windows I/O operation failed."
                )
            } catch (error: SecurityException) {
                result(
                    command,
                    CommandStatus.PERMISSION_REQUIRED,
                    false,
                    "windows_permission_denied",
                    error.message ?: "Windows denied this operation."
                )
            }
        }

    private fun launchApp(command: DeviceCommand, appId: String): DeviceCommandResult {
        val executable = when (appId) {
            "notepad" -> "notepad.exe"
            "calculator" -> "calc.exe"
            "explorer" -> "explorer.exe"
            else -> return result(
                command,
                CommandStatus.UNSUPPORTED,
                false,
                "application_not_allowlisted"
            )
        }
        val process = ProcessBuilder(executable).start()
        val exited = process.waitFor(250, TimeUnit.MILLISECONDS)
        if (exited && process.exitValue() != 0) {
            return result(
                command,
                CommandStatus.FAILED,
                false,
                "application_start_failed",
                "Windows returned a non-zero launch result."
            )
        }
        return result(
            command,
            CommandStatus.VERIFIED,
            true,
            "application_launch_accepted",
            "Windows accepted the allowlisted application launch."
        )
    }

    private fun searchFiles(
        command: DeviceCommand,
        rootId: String,
        query: String
    ): DeviceCommandResult {
        val home = Path.of(System.getProperty("user.home")).toAbsolutePath().normalize()
        val rootName = when (rootId) {
            "documents" -> "Documents"
            "downloads" -> "Downloads"
            else -> return result(
                command,
                CommandStatus.UNSUPPORTED,
                false,
                "file_root_not_allowlisted"
            )
        }
        val root = home.resolve(rootName).normalize()
        if (!root.startsWith(home) || !Files.isDirectory(root)) {
            return result(command, CommandStatus.FAILED, false, "permitted_root_unavailable")
        }

        val matches = ArrayList<Path>()
        var inspected = 0
        Files.walk(root, 3).use { paths ->
            val iterator = paths.iterator()
            while (iterator.hasNext() && inspected < MAX_FILES_INSPECTED && matches.size < MAX_RESULTS) {
                val path = iterator.next()
                inspected++
                if (Files.isRegularFile(path) &&
                    path.fileName.toString().contains(query, ignoreCase = true)
                ) matches.add(path)
            }
        }
        val verified = matches.filter(Files::exists)
        lastLocalOutput = if (verified.isEmpty()) {
            "No matching files were found in $rootName."
        } else {
            verified.joinToString("\n") { it.toAbsolutePath().toString() }
        }
        return result(
            command,
            CommandStatus.VERIFIED,
            true,
            "filesystem_readback",
            "${verified.size} matching file(s) found in $rootName."
        )
    }

    private fun lockDesktop(command: DeviceCommand): DeviceCommandResult {
        check(
            User32.INSTANCE.LockWorkStation()
        ) { "Windows did not accept the workstation lock request." }
        return result(
            command,
            CommandStatus.VERIFIED,
            true,
            "workstation_lock_accepted",
            "Windows accepted the workstation lock request."
        )
    }

    private fun result(
        command: DeviceCommand,
        status: CommandStatus,
        verified: Boolean,
        detailCode: String,
        message: String = detailCode
    ) = DeviceCommandResult(
        commandId = command.commandId,
        status = status,
        verified = verified,
        detailCode = detailCode,
        completedAtEpochMillis = System.currentTimeMillis()
    ).also {
        lastLocalOutput = message.take(2_000)
    }

    private interface User32 : StdCallLibrary {
        fun LockWorkStation(): Boolean

        companion object {
            val INSTANCE: User32 by lazy {
                Native.load("user32", User32::class.java)
            }
        }
    }

    private companion object {
        const val MAX_FILES_INSPECTED = 5_000
        const val MAX_RESULTS = 50
    }
}
