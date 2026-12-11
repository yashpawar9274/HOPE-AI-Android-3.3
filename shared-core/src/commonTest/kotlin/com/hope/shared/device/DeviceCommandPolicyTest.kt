package com.hope.shared.device

import com.hope.shared.task.TaskRecord
import com.hope.shared.task.SharedTaskPriority
import com.hope.shared.task.SharedTaskStatus
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertTrue

class DeviceCommandPolicyTest {
    private fun command(action: DeviceAction) = DeviceCommand(
        commandId = "command-1",
        idempotencyKey = "idempotency-1",
        userId = "user-1",
        sourceDeviceId = "android-1",
        destinationDeviceId = "windows-1",
        createdAtEpochMillis = 1_000,
        expiresAtEpochMillis = 60_000,
        requiredPermissions = setOf(DeviceCommandPolicy.requiredPermission(action)),
        riskCategory = DeviceCommandPolicy.riskCategory(action),
        action = action
    )

    @Test
    fun acceptsCommandOnlyForAuthenticatedDestinationAndValidWindow() {
        val command = command(DeviceAction.OpenPermittedApp("browser"))
        assertEquals(
            CommandValidation.Valid,
            DeviceCommandPolicy.validate(command, "user-1", "windows-1", 2_000)
        )
        assertEquals(
            CommandValidation.Invalid("user_mismatch"),
            DeviceCommandPolicy.validate(command, "user-2", "windows-1", 2_000)
        )
        assertEquals(
            CommandValidation.Invalid("destination_mismatch"),
            DeviceCommandPolicy.validate(command, "user-1", "windows-2", 2_000)
        )
        assertEquals(
            CommandValidation.Invalid("command_expired_or_out_of_bounds"),
            DeviceCommandPolicy.validate(command, "user-1", "windows-1", 60_000)
        )
    }

    @Test
    fun rejectsUnboundedOrInvalidActionArguments() {
        val arbitraryAppPath = command(DeviceAction.OpenPermittedApp("C:\\Windows\\System32\\cmd.exe"))
        val invalidTimer = command(DeviceAction.CreateTimer(0, "timer"))
        assertEquals(
            CommandValidation.Invalid("action_arguments_invalid"),
            DeviceCommandPolicy.validate(arbitraryAppPath, "user-1", "windows-1", 2_000)
        )
        assertEquals(
            CommandValidation.Invalid("action_arguments_invalid"),
            DeviceCommandPolicy.validate(invalidTimer, "user-1", "windows-1", 2_000)
        )
    }

    @Test
    fun marksDesktopLockForConfirmationAndRequiresVerifiedResult() {
        assertTrue(DeviceCommandPolicy.requiresConfirmation(DeviceAction.LockDesktop))
        assertFalse(DeviceCommandPolicy.requiresConfirmation(DeviceAction.CreateTimer(60, "tea")))
        val pending = DeviceCommandResult("command-1", CommandStatus.ACKNOWLEDGED, false, "accepted", null)
        val verified = DeviceCommandResult("command-1", CommandStatus.VERIFIED, true, "readback_ok", 5_000)
        assertFalse(DeviceCommandPolicy.isVerifiedSuccess(pending))
        assertTrue(DeviceCommandPolicy.isVerifiedSuccess(verified))
    }

    @Test
    fun allowsTaskUpsertOnlyWithBoundedRequiredFields() {
        val task = TaskRecord(
            id = "task-1",
            userId = "user-1",
            title = "Review",
            priority = SharedTaskPriority.HIGH,
            status = SharedTaskStatus.PLANNED,
            timeZoneId = "America/Los_Angeles",
            createdAtEpochMillis = 1,
            updatedAtEpochMillis = 10
        )
        val valid = command(DeviceAction.UpsertTask(task))
        val invalid = command(DeviceAction.UpsertTask(task.copy(title = " ".repeat(201))))
        assertEquals(
            CommandValidation.Valid,
            DeviceCommandPolicy.validate(valid, "user-1", "windows-1", 2_000)
        )
        assertEquals(
            CommandValidation.Invalid("action_arguments_invalid"),
            DeviceCommandPolicy.validate(invalid, "user-1", "windows-1", 2_000)
        )
    }
}
