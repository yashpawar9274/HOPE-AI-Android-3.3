package com.hope.desktop.platform

import com.hope.shared.device.CommandStatus
import com.hope.shared.device.CommandRisk
import com.hope.shared.device.DeviceAction
import com.hope.shared.device.DeviceCommand
import com.hope.shared.device.DeviceCommandPolicy
import com.hope.shared.device.DeviceCommandResult
import com.hope.shared.device.PermissionScope

fun interface WindowsActionPort {
    suspend fun execute(command: DeviceCommand): DeviceCommandResult
}

fun interface WindowsConfirmation {
    suspend fun confirm(command: DeviceCommand): Boolean
}

class WindowsActionAdapter(
    private val authenticatedUserId: String,
    private val localDeviceId: String,
    private val grantedPermissions: () -> Set<PermissionScope>,
    private val confirmation: WindowsConfirmation,
    private val actionPort: WindowsActionPort
) {
    suspend fun execute(command: DeviceCommand, nowEpochMillis: Long): DeviceCommandResult {
        val validation = DeviceCommandPolicy.validate(
            command = command,
            authenticatedUserId = authenticatedUserId,
            receivingDeviceId = localDeviceId,
            nowEpochMillis = nowEpochMillis
        )
        when (validation) {
            is com.hope.shared.device.CommandValidation.Invalid -> {
                return DeviceCommandResult(
                    commandId = command.commandId,
                    status = CommandStatus.REJECTED,
                    verified = false,
                    detailCode = validation.reason,
                    completedAtEpochMillis = nowEpochMillis
                )
            }
            com.hope.shared.device.CommandValidation.Valid -> Unit
        }

        val requiredPermission = DeviceCommandPolicy.requiredPermission(command.action)
        if (requiredPermission !in grantedPermissions()) {
            return DeviceCommandResult(
                commandId = command.commandId,
                status = CommandStatus.PERMISSION_REQUIRED,
                verified = false,
                detailCode = requiredPermission.name.lowercase(),
                completedAtEpochMillis = nowEpochMillis
            )
        }

        if ((DeviceCommandPolicy.requiresConfirmation(command.action) ||
                command.riskCategory == CommandRisk.HIGH) &&
            !confirmation.confirm(command)
        ) {
            return DeviceCommandResult(
                commandId = command.commandId,
                status = CommandStatus.CANCELLED,
                verified = false,
                detailCode = "user_declined",
                completedAtEpochMillis = nowEpochMillis
            )
        }

        val result = actionPort.execute(command)
        require(result.commandId == command.commandId) {
            "The Windows action port returned a result for a different command."
        }
        if (result.status == CommandStatus.VERIFIED &&
            !DeviceCommandPolicy.isVerifiedSuccess(result)
        ) {
            return result.copy(
                status = CommandStatus.FAILED,
                verified = false,
                detailCode = "verification_evidence_missing"
            )
        }
        return result
    }
}
