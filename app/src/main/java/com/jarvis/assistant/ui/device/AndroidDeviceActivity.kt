package com.jarvis.assistant.ui.device

import android.Manifest
import android.content.Intent
import android.os.Build
import android.os.Bundle
import android.provider.Settings
import android.view.ViewGroup
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.ScrollView
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.core.app.NotificationManagerCompat
import androidx.core.content.ContextCompat
import androidx.lifecycle.lifecycleScope
import com.google.android.material.button.MaterialButton
import com.google.android.material.dialog.MaterialAlertDialogBuilder
import com.hope.shared.device.CommandStatus
import com.hope.shared.device.DeviceAction
import com.hope.shared.device.DeviceCommand
import com.hope.shared.device.DeviceCommandPolicy
import com.hope.shared.device.DeviceCommandResult
import com.hope.shared.task.SharedTaskPriority
import com.hope.shared.task.TaskRecord
import com.jarvis.assistant.data.device.DeviceControlException
import com.jarvis.assistant.data.device.DeviceControlRepository
import com.jarvis.assistant.data.device.IncomingDeviceCommand
import com.jarvis.assistant.data.supabase.SupabaseConfiguration
import com.jarvis.assistant.license.LicenseManager
import com.jarvis.assistant.reminder.ReminderManager
import com.jarvis.assistant.task.TaskRepository
import com.jarvis.assistant.ui.common.HopeButtonStyler
import com.jarvis.assistant.util.ThemeManager
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.launch
import org.json.JSONObject
import java.time.ZoneId
import java.util.UUID

class AndroidDeviceActivity : AppCompatActivity() {
    private lateinit var root: LinearLayout
    private lateinit var codeInput: EditText
    private lateinit var deviceList: LinearLayout
    private lateinit var status: TextView
    private val repository by lazy { DeviceControlRepository(this) }

    override fun onCreate(savedInstanceState: Bundle?) {
        ThemeManager.applyTheme(this)
        super.onCreate(savedInstanceState)
        ThemeManager.applyDynamicBackground(window.decorView)

        val content = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp(20), dp(20), dp(20), dp(28))
        }
        root = content
        val scroll = ScrollView(this).apply { addView(content) }
        setContentView(scroll)

        addLabel("Paired devices", 26)
        addLabel(
            "Pairing uses your signed-in Firebase account. Windows receives only the permissions you approve. Commands are reviewed here before Android performs them.",
            14
        )
        status = addLabel(
            if (SupabaseConfiguration.publicClient.isConfigured) {
                "Device service is configured."
            } else {
                "Supabase URL and publishable key are not configured in this build."
            },
            13
        )

        addButton("Enable this Android phone", HopeButtonStyler.Variant.PRIMARY) { confirmAndroidRegistration() }
        codeInput = EditText(this).apply {
            hint = "Enter the 10-character code shown on Windows"
            isSingleLine = true
            filters = arrayOf(android.text.InputFilter.LengthFilter(16))
            inputType = android.text.InputType.TYPE_CLASS_TEXT or
                android.text.InputType.TYPE_TEXT_FLAG_CAP_CHARACTERS
        }
        root.addView(codeInput, matchWrap())
        addButton("Review and approve Windows pairing", HopeButtonStyler.Variant.PRIMARY) { showPermissionApproval() }
        addButton("Refresh paired devices", HopeButtonStyler.Variant.OUTLINED) { refreshDevices() }
        addButton("Check incoming commands", HopeButtonStyler.Variant.PRIMARY) { checkIncomingCommands() }
        addButton("Notification settings", HopeButtonStyler.Variant.TEXT) {
            startActivity(
                Intent(Settings.ACTION_APP_NOTIFICATION_SETTINGS)
                    .putExtra(Settings.EXTRA_APP_PACKAGE, packageName)
            )
        }
        deviceList = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(0, dp(12), 0, 0)
        }
        root.addView(deviceList, matchWrap())
        refreshDevices()
    }

    private fun confirmAndroidRegistration() {
        MaterialAlertDialogBuilder(this)
            .setTitle("Enable this Android phone?")
            .setMessage(
                "This registers the phone to your signed-in HOPE account so you can review commands from paired devices. " +
                    "Commands still require your approval here."
            )
            .setPositiveButton("Enable") { _, _ ->
                lifecycleScope.launch {
                    runOperation("Registering this phone…") {
                        repository.registerAndroidDevice()
                        refreshDevices()
                        "This Android phone is registered."
                    }
                }
            }
            .setNegativeButton("Cancel", null)
            .show()
    }

    private fun showPermissionApproval() {
        val options = arrayOf(
            "Use the server-authorized Gemini text service",
            "Send allowlisted commands to this phone",
            "Receive allowlisted commands from this phone",
            "Synchronize task records",
            "Search cloud memories for this device's replies"
        )
        val scopes = arrayOf("AI_TEXT", "COMMAND_SEND", "COMMAND_RECEIVE", "TASK_SYNC", "MEMORY_READ")
        val selected = booleanArrayOf(true, false, false, false, false)
        MaterialAlertDialogBuilder(this)
            .setTitle("Windows permissions")
            .setMessage(
                "Approve only what you want this Windows device to use. Sensitive actions still require local confirmation."
            )
            .setMultiChoiceItems(options, selected) { _, which, checked ->
                selected[which] = checked
            }
            .setPositiveButton("Approve this device") { _, _ ->
                val code = codeInput.text?.toString()?.trim().orEmpty()
                if (code.isBlank()) {
                    status.text = "Enter the pairing code shown in the Windows app."
                    return@setPositiveButton
                }
                lifecycleScope.launch {
                    runOperation("Approving the Windows device…") {
                        val granted = scopes.filterIndexed { index, _ -> selected[index] }.toSet()
                        val id = repository.approvePairing(code, granted)
                        codeInput.text?.clear()
                        refreshDevices()
                        "Windows device paired: $id"
                    }
                }
            }
            .setNegativeButton("Cancel", null)
            .show()
    }

    private fun refreshDevices() {
        lifecycleScope.launch {
            runOperation("Loading paired devices…") {
                val devices = repository.listDevices()
                deviceList.removeAllViews()
                if (devices.isEmpty()) {
                    deviceList.addView(textView("No devices are registered for this account.", 14))
                }
                devices.forEach { device ->
                    val card = LinearLayout(this@AndroidDeviceActivity).apply {
                        orientation = LinearLayout.VERTICAL
                        setPadding(dp(14), dp(12), dp(14), dp(12))
                        setBackgroundResource(com.jarvis.assistant.R.drawable.bg_jarvis_card)
                        layoutParams = matchWrap().apply { bottomMargin = dp(8) }
                    }
                    card.addView(textView("${device.displayName} · ${device.platform}", 16))
                    card.addView(textView(
                        "${device.presence}${if (device.revoked) " · revoked" else ""}\n" +
                            "Permissions: ${device.permissionScopes.joinToString().ifBlank { "none" }}\n" +
                            "ID: ${device.deviceId}",
                        12
                    ))
                    if (!device.revoked) {
                        val revoke = MaterialButton(this@AndroidDeviceActivity).apply {
                            text = "Revoke device"
                            HopeButtonStyler.apply(this, HopeButtonStyler.Variant.DESTRUCTIVE)
                            setOnClickListener { confirmRevoke(device.deviceId, device.displayName) }
                        }
                        card.addView(revoke)
                    }
                    deviceList.addView(card)
                }
                "${devices.size} device record(s) loaded."
            }
        }
    }

    private fun confirmRevoke(deviceId: String, displayName: String) {
        MaterialAlertDialogBuilder(this)
            .setTitle("Revoke $displayName?")
            .setMessage("Revocation immediately invalidates its Windows session and cancels its pending commands.")
            .setPositiveButton("Revoke") { _, _ ->
                lifecycleScope.launch {
                    runOperation("Revoking device…") {
                        repository.revokeDevice(deviceId)
                        refreshDevices()
                        "Device revoked."
                    }
                }
            }
            .setNegativeButton("Keep device", null)
            .show()
    }

    private fun checkIncomingCommands() {
        lifecycleScope.launch {
            runOperation("Checking for device commands…") {
                val commands = repository.pollAndroidCommands()
                if (commands.isEmpty()) {
                    "No pending device commands."
                } else {
                    reviewCommandAt(commands, 0)
                    "Review each command before allowing it to run."
                }
            }
        }
    }

    private fun reviewCommandAt(commands: List<IncomingDeviceCommand>, index: Int) {
        if (index >= commands.size || isFinishing) return
        val command = commands[index]
        val description = commandDescription(command)
        MaterialAlertDialogBuilder(this)
            .setTitle("Review device command")
            .setMessage(
                "$description\n\nThis command expires at ${java.time.Instant.ofEpochMilli(command.expiresAtEpochMillis)}. " +
                    "Allow it only if you recognize the request."
            )
            .setPositiveButton("Allow once") { _, _ ->
                lifecycleScope.launch {
                    executeCommand(command)
                    reviewCommandAt(commands, index + 1)
                }
            }
            .setNegativeButton("Deny") { _, _ ->
                lifecycleScope.launch {
                    reportCommand(
                        command,
                        CommandStatus.CANCELLED,
                        verified = false,
                        detailCode = "user_declined",
                        message = "User declined the command."
                    )
                    reviewCommandAt(commands, index + 1)
                }
            }
            .setOnCancelListener {
                lifecycleScope.launch {
                    reportCommand(
                        command,
                        CommandStatus.CANCELLED,
                        verified = false,
                        detailCode = "review_dismissed",
                        message = "Command review was dismissed."
                    )
                    reviewCommandAt(commands, index + 1)
                }
            }
            .show()
    }

    private suspend fun executeCommand(incoming: IncomingDeviceCommand) {
        val user = LicenseManager.currentUser(this)
        if (user == null) {
            reportCommand(incoming, CommandStatus.REJECTED, false, "signed_out", "Sign-in is required.")
            return
        }
        val now = System.currentTimeMillis()
        val action = parseAction(incoming, user.uid, now)
        if (action == null || !isUuid(incoming.commandId) || !isUuid(incoming.sourceDeviceId)) {
            reportCommand(incoming, CommandStatus.REJECTED, false, "action_invalid", "The action failed local validation.")
            return
        }
        val localDeviceId = LicenseManager.deviceId(this)
        val command = DeviceCommand(
            commandId = incoming.commandId,
            idempotencyKey = incoming.commandId,
            userId = user.uid,
            sourceDeviceId = incoming.sourceDeviceId,
            destinationDeviceId = localDeviceId,
            createdAtEpochMillis = now,
            expiresAtEpochMillis = incoming.expiresAtEpochMillis,
            requiredPermissions = setOf(DeviceCommandPolicy.requiredPermission(action)),
            riskCategory = DeviceCommandPolicy.riskCategory(action),
            action = action
        )
        when (
            val validation = DeviceCommandPolicy.validate(
                command,
                authenticatedUserId = user.uid,
                receivingDeviceId = localDeviceId,
                nowEpochMillis = now
            )
        ) {
            is com.hope.shared.device.CommandValidation.Invalid -> {
                reportCommand(incoming, CommandStatus.REJECTED, false, validation.reason, "The command failed local policy validation.")
                return
            }
            com.hope.shared.device.CommandValidation.Valid -> Unit
        }

        try {
            val (status, detail, message) = when (action) {
                is DeviceAction.CreateTimer -> scheduleReminder(
                    incoming.commandId,
                    action.durationSeconds,
                    action.label,
                    now
                )
                is DeviceAction.ScheduleAlarm -> scheduleAlarm(
                    incoming.commandId,
                    action.atEpochMillis,
                    action.label
                )
                DeviceAction.DisplayMobileTaskStatus -> {
                    val tasks = TaskRepository(this, user.uid).list()
                    Triple(
                        CommandStatus.VERIFIED,
                        "task_database_readback",
                        "HOPE found ${tasks.size} task(s)."
                    )
                }
                is DeviceAction.UpsertTask -> {
                    val saved = TaskRepository(this, user.uid).upsertExternal(
                        taskId = action.task.id,
                        title = action.task.title,
                        description = action.task.description,
                        priority = action.task.priority.name,
                        deadlineAtMillis = action.task.deadlineAtEpochMillis
                    )
                    Triple(
                        CommandStatus.VERIFIED,
                        "task_database_readback",
                        "Task saved: ${saved.title}"
                    )
                }
                else -> Triple(
                    CommandStatus.UNSUPPORTED,
                    "android_action_unsupported",
                    "This action is not supported on Android."
                )
            }
            reportCommand(incoming, status, status == CommandStatus.VERIFIED, detail, message)
            Toast.makeText(this, message, Toast.LENGTH_LONG).show()
        } catch (error: CancellationException) {
            throw error
        } catch (error: Exception) {
            reportCommand(
                incoming,
                CommandStatus.FAILED,
                verified = false,
                detailCode = "android_execution_failed",
                message = error.message ?: error.javaClass.simpleName
            )
        }
    }

    private suspend fun scheduleReminder(
        commandId: String,
        durationSeconds: Int,
        label: String,
        now: Long
    ): Triple<CommandStatus, String, String> {
        if (!notificationsEnabled()) {
            return Triple(
                CommandStatus.PERMISSION_REQUIRED,
                "notifications_permission_required",
                "Enable HOPE notifications in Android settings, then request the timer again."
            )
        }
        val triggerAt = now + durationSeconds * 1_000L
        val manager = ReminderManager(this)
        val existing = manager.listPending()
            .firstOrNull { it.taskId == commandId }
        if (existing != null) {
            return Triple(CommandStatus.VERIFIED, "reminder_database_readback", "Timer is already scheduled.")
        }
        val reminder = manager.create("Timer: $label", triggerAt, taskId = commandId)
        val verified = manager.listPending().any { it.id == reminder.id && it.taskId == commandId }
        return if (verified) {
            Triple(CommandStatus.VERIFIED, "reminder_database_readback", "Timer scheduled: $label")
        } else {
            Triple(CommandStatus.FAILED, "reminder_not_found", "HOPE could not verify the saved timer.")
        }
    }

    private suspend fun scheduleAlarm(
        commandId: String,
        triggerAt: Long,
        label: String
    ): Triple<CommandStatus, String, String> {
        if (!notificationsEnabled()) {
            return Triple(
                CommandStatus.PERMISSION_REQUIRED,
                "notifications_permission_required",
                "Enable HOPE notifications in Android settings, then request the alarm again."
            )
        }
        val manager = ReminderManager(this)
        val existing = manager.listPending()
            .firstOrNull { it.taskId == commandId }
        if (existing != null) {
            return Triple(CommandStatus.VERIFIED, "reminder_database_readback", "Alarm is already scheduled.")
        }
        val reminder = manager.create("Alarm: $label", triggerAt, taskId = commandId)
        val verified = manager.listPending().any { it.id == reminder.id && it.taskId == commandId }
        return if (verified) {
            Triple(CommandStatus.VERIFIED, "reminder_database_readback", "Alarm reminder scheduled: $label")
        } else {
            Triple(CommandStatus.FAILED, "reminder_not_found", "HOPE could not verify the saved alarm.")
        }
    }

    private fun parseAction(
        command: IncomingDeviceCommand,
        userId: String,
        now: Long
    ): DeviceAction? {
        val args = command.args
        return when (command.type) {
            "create_timer" -> {
                val seconds = args.optInt("durationSeconds", 0)
                val label = args.optString("label")
                if (seconds in 1..86_400 && label.length <= 80) {
                    DeviceAction.CreateTimer(seconds, label)
                } else null
            }
            "schedule_alarm" -> {
                val at = args.optLong("atEpochMillis", 0L)
                val label = args.optString("label")
                if (at > now && label.isNotBlank() && label.length <= 80) {
                    DeviceAction.ScheduleAlarm(at, label)
                } else null
            }
            "display_mobile_task_status" -> DeviceAction.DisplayMobileTaskStatus
            "upsert_task" -> {
                val taskId = args.optString("taskId")
                val priority = runCatching {
                    SharedTaskPriority.valueOf(args.optString("priority"))
                }.getOrNull() ?: return null
                if (!isUuid(taskId)) return null
                val deadline = if (args.isNull("deadlineAtEpochMillis")) {
                    null
                } else {
                    args.optLong("deadlineAtEpochMillis", 0L).takeIf { it > now } ?: return null
                }
                val title = args.optString("title")
                val description = args.optString("description")
                if (title.isBlank() || title.length > 200 || description.length > 4_000) return null
                val task = TaskRecord(
                    id = taskId,
                    userId = userId,
                    title = title.trim(),
                    description = description,
                    priority = priority,
                    deadlineAtEpochMillis = deadline,
                    timeZoneId = ZoneId.systemDefault().id,
                    createdAtEpochMillis = now,
                    updatedAtEpochMillis = now
                )
                DeviceAction.UpsertTask(task)
            }
            else -> null
        }
    }

    private suspend fun reportCommand(
        command: IncomingDeviceCommand,
        status: CommandStatus,
        verified: Boolean,
        detailCode: String,
        message: String
    ) {
        try {
            repository.completeAndroidCommand(
                commandId = command.commandId,
                status = status.name,
                result = JSONObject()
                    .put("verified", verified)
                    .put("detailCode", detailCode.take(120))
                    .put("completedAtEpochMillis", System.currentTimeMillis())
                    .put("message", message.take(500))
            )
        } catch (error: DeviceControlException) {
            this@AndroidDeviceActivity.status.text =
                "The action result could not be recorded: ${error.message}"
        }
    }

    private fun commandDescription(command: IncomingDeviceCommand): String = when (command.type) {
        "create_timer" ->
            "Create a ${command.args.optInt("durationSeconds")} second HOPE reminder timer: ${command.args.optString("label")}"
        "schedule_alarm" ->
            "Schedule a HOPE reminder for ${java.time.Instant.ofEpochMilli(command.args.optLong("atEpochMillis"))}: ${command.args.optString("label")}"
        "display_mobile_task_status" -> "Read the number of tasks stored in HOPE on this phone."
        "upsert_task" ->
            "Add task '${command.args.optString("title")}' with priority ${command.args.optString("priority")}."
        else -> "Unsupported Android action: ${command.type}"
    }

    private suspend fun runOperation(progress: String, operation: suspend () -> String) {
        status.text = progress
        try {
            status.text = operation()
        } catch (error: CancellationException) {
            throw error
        } catch (error: DeviceControlException) {
            status.text = error.message ?: "Device operation failed."
        } catch (error: Exception) {
            status.text = "Device operation failed: ${error.message ?: error.javaClass.simpleName}"
        }
    }

    private fun notificationsEnabled(): Boolean =
        NotificationManagerCompat.from(this).areNotificationsEnabled() &&
            (Build.VERSION.SDK_INT < Build.VERSION_CODES.TIRAMISU ||
                ContextCompat.checkSelfPermission(this, Manifest.permission.POST_NOTIFICATIONS) ==
                android.content.pm.PackageManager.PERMISSION_GRANTED)

    private fun addButton(
        label: String,
        variant: HopeButtonStyler.Variant,
        action: () -> Unit
    ) {
        root.addView(MaterialButton(this).apply {
            text = label
            HopeButtonStyler.apply(this, variant)
            setOnClickListener { action() }
        }, matchWrap().apply { topMargin = dp(8) })
    }

    private fun addLabel(text: String, size: Int): TextView =
        textView(text, size).also { view ->
            root.addView(view, matchWrap().apply { bottomMargin = dp(8) })
        }

    private fun textView(text: String, size: Int) = TextView(this).apply {
        this.text = text
        textSize = size.toFloat()
        setTextColor(ContextCompat.getColor(this@AndroidDeviceActivity, com.jarvis.assistant.R.color.text_primary))
        setPadding(dp(2), dp(5), dp(2), dp(5))
    }

    private fun matchWrap() = LinearLayout.LayoutParams(
        ViewGroup.LayoutParams.MATCH_PARENT,
        ViewGroup.LayoutParams.WRAP_CONTENT
    )

    private fun dp(value: Int): Int = (value * resources.displayMetrics.density).toInt()

    private fun isUuid(value: String): Boolean =
        runCatching { UUID.fromString(value) }.isSuccess
}
