package com.hope.desktop.platform

import com.hope.shared.device.CommandStatus
import com.hope.shared.device.DeviceAction
import com.hope.shared.device.DeviceCommand
import com.hope.shared.device.DeviceCommandPolicy
import com.hope.shared.device.DeviceCommandResult
import com.hope.shared.device.PermissionScope
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertTrue

class WindowsActionAdapterTest {
    private fun command(action: DeviceAction) = DeviceCommand(
        commandId = "command-1",
        idempotencyKey = "idempotency-1",
        userId = "user-1",
        sourceDeviceId = "android-1",
        destinationDeviceId = "windows-1",
        createdAtEpochMillis = 1_000,
        expiresAtEpochMillis = 30_000,
        requiredPermissions = setOf(DeviceCommandPolicy.requiredPermission(action)),
        riskCategory = DeviceCommandPolicy.riskCategory(action),
        action = action
    )

    @Test
    fun refusesActionsWithoutPermissionBeforeCallingPlatform() {
        var invoked = false
        val adapter = WindowsActionAdapter(
            authenticatedUserId = "user-1",
            localDeviceId = "windows-1",
            grantedPermissions = { emptySet() },
            confirmation = WindowsConfirmation { true },
            actionPort = WindowsActionPort { command ->
                invoked = true
                DeviceCommandResult(command.commandId, CommandStatus.VERIFIED, true, "ok", 5_000)
            }
        )

        val result = kotlinx.coroutines.runBlocking {
            adapter.execute(command(DeviceAction.CreateTimer(60, "tea")), 2_000)
        }

        assertEquals(CommandStatus.PERMISSION_REQUIRED, result.status)
        assertFalse(invoked)
    }

    @Test
    fun requiresLocalConfirmationForSensitiveFileSearch() {
        var invoked = false
        val adapter = WindowsActionAdapter(
            authenticatedUserId = "user-1",
            localDeviceId = "windows-1",
            grantedPermissions = { setOf(PermissionScope.PERMITTED_FILE_SEARCH) },
            confirmation = WindowsConfirmation { false },
            actionPort = WindowsActionPort { command ->
                invoked = true
                DeviceCommandResult(command.commandId, CommandStatus.VERIFIED, true, "readback", 5_000)
            }
        )

        val result = kotlinx.coroutines.runBlocking {
            adapter.execute(command(DeviceAction.FindPermittedFiles("documents", "budget")), 2_000)
        }

        assertEquals(CommandStatus.CANCELLED, result.status)
        assertFalse(invoked)
    }

    @Test
    fun rejectsCommandsForAnotherAccountAndRequiresVerifiedResult() {
        var invoked = false
        val adapter = WindowsActionAdapter(
            authenticatedUserId = "user-1",
            localDeviceId = "windows-1",
            grantedPermissions = { setOf(PermissionScope.DESKTOP_TASK_STATUS_READ) },
            confirmation = WindowsConfirmation { true },
            actionPort = WindowsActionPort { command ->
                invoked = true
                DeviceCommandResult(command.commandId, CommandStatus.VERIFIED, true, "readback", null)
            }
        )

        val wrongOwner = command(DeviceAction.DisplayDesktopTaskStatus).copy(userId = "user-2")
        val rejected = kotlinx.coroutines.runBlocking { adapter.execute(wrongOwner, 2_000) }
        assertEquals(CommandStatus.REJECTED, rejected.status)
        assertFalse(invoked)

        val unverified = kotlinx.coroutines.runBlocking {
            adapter.execute(command(DeviceAction.DisplayDesktopTaskStatus), 2_000)
        }
        assertEquals(CommandStatus.FAILED, unverified.status)
        assertEquals("verification_evidence_missing", unverified.detailCode)
        assertTrue(invoked)
    }
}
