package com.hope.shared.device

import com.hope.shared.task.TaskRecord

enum class DevicePlatform {
    ANDROID,
    WINDOWS
}

enum class DevicePresence {
    ONLINE,
    OFFLINE,
    REVOKED
}

enum class PermissionScope {
    PERMITTED_APP_LAUNCH,
    PERMITTED_FILE_SEARCH,
    DESKTOP_LOCK,
    DESKTOP_TASK_STATUS_READ,
    TIMER_CREATE,
    ALARM_CREATE,
    MOBILE_TASK_STATUS_READ,
    TASK_WRITE
}

enum class CommandRisk {
    LOW,
    MODERATE,
    HIGH
}

data class PairedDevice(
    val deviceId: String,
    val displayName: String,
    val platform: DevicePlatform,
    val presence: DevicePresence,
    val lastSeenAtEpochMillis: Long?,
    val revokedAtEpochMillis: Long? = null
)

data class PairingChallenge(
    val challengeId: String,
    val shortCode: String,
    val expiresAtEpochMillis: Long
)

sealed interface DeviceAction {
    data class OpenPermittedApp(val appId: String) : DeviceAction
    data class FindPermittedFiles(val rootId: String, val query: String) : DeviceAction
    data object LockDesktop : DeviceAction
    data object DisplayDesktopTaskStatus : DeviceAction
    data class CreateTimer(val durationSeconds: Int, val label: String) : DeviceAction
    data class ScheduleAlarm(val atEpochMillis: Long, val label: String) : DeviceAction
    data object DisplayMobileTaskStatus : DeviceAction
    data class UpsertTask(val task: TaskRecord) : DeviceAction
}

data class DeviceCommand(
    val commandId: String,
    val idempotencyKey: String,
    val userId: String,
    val sourceDeviceId: String,
    val destinationDeviceId: String,
    val createdAtEpochMillis: Long,
    val expiresAtEpochMillis: Long,
    val requiredPermissions: Set<PermissionScope>,
    val riskCategory: CommandRisk,
    val action: DeviceAction
)

enum class CommandStatus {
    QUEUED,
    ACKNOWLEDGED,
    AWAITING_CONFIRMATION,
    RUNNING,
    VERIFIED,
    PERMISSION_REQUIRED,
    UNSUPPORTED,
    FAILED,
    REJECTED,
    EXPIRED,
    CANCELLED
}

data class DeviceCommandResult(
    val commandId: String,
    val status: CommandStatus,
    val verified: Boolean,
    val detailCode: String,
    val completedAtEpochMillis: Long?
)

sealed interface CommandValidation {
    data object Valid : CommandValidation
    data class Invalid(val reason: String) : CommandValidation
}

object DeviceCommandPolicy {
    const val MAX_COMMAND_LIFETIME_MILLIS = 10 * 60 * 1000L

    fun requiredPermission(action: DeviceAction): PermissionScope =
        when (action) {
            is DeviceAction.OpenPermittedApp -> PermissionScope.PERMITTED_APP_LAUNCH
            is DeviceAction.FindPermittedFiles -> PermissionScope.PERMITTED_FILE_SEARCH
            DeviceAction.LockDesktop -> PermissionScope.DESKTOP_LOCK
            DeviceAction.DisplayDesktopTaskStatus -> PermissionScope.DESKTOP_TASK_STATUS_READ
            is DeviceAction.CreateTimer -> PermissionScope.TIMER_CREATE
            is DeviceAction.ScheduleAlarm -> PermissionScope.ALARM_CREATE
            DeviceAction.DisplayMobileTaskStatus -> PermissionScope.MOBILE_TASK_STATUS_READ
            is DeviceAction.UpsertTask -> PermissionScope.TASK_WRITE
        }

    fun requiresConfirmation(action: DeviceAction): Boolean =
        action == DeviceAction.LockDesktop || action is DeviceAction.FindPermittedFiles

    fun riskCategory(action: DeviceAction): CommandRisk =
        when (action) {
            is DeviceAction.FindPermittedFiles,
            DeviceAction.LockDesktop -> CommandRisk.HIGH
            is DeviceAction.OpenPermittedApp,
            DeviceAction.DisplayDesktopTaskStatus,
            is DeviceAction.ScheduleAlarm,
            DeviceAction.DisplayMobileTaskStatus -> CommandRisk.MODERATE
            is DeviceAction.CreateTimer,
            is DeviceAction.UpsertTask -> CommandRisk.LOW
        }

    fun validate(
        command: DeviceCommand,
        authenticatedUserId: String,
        receivingDeviceId: String,
        nowEpochMillis: Long
    ): CommandValidation {
        if (command.userId != authenticatedUserId) return CommandValidation.Invalid("user_mismatch")
        if (command.destinationDeviceId != receivingDeviceId) {
            return CommandValidation.Invalid("destination_mismatch")
        }
        if (command.sourceDeviceId.isBlank() || command.sourceDeviceId == receivingDeviceId) {
            return CommandValidation.Invalid("source_device_invalid")
        }
        if (command.commandId.isBlank() || command.commandId.length > 128 ||
            command.idempotencyKey.isBlank() || command.idempotencyKey.length > 128
        ) return CommandValidation.Invalid("command_identity_invalid")
        if (command.createdAtEpochMillis > nowEpochMillis + 30_000L ||
            command.expiresAtEpochMillis <= nowEpochMillis ||
            command.expiresAtEpochMillis <= command.createdAtEpochMillis ||
            command.expiresAtEpochMillis - command.createdAtEpochMillis > MAX_COMMAND_LIFETIME_MILLIS
        ) return CommandValidation.Invalid("command_expired_or_out_of_bounds")
        if (command.requiredPermissions != setOf(requiredPermission(command.action))) {
            return CommandValidation.Invalid("permission_requirements_invalid")
        }
        if (command.riskCategory != riskCategory(command.action)) {
            return CommandValidation.Invalid("risk_category_invalid")
        }

        val actionValid = when (val action = command.action) {
            is DeviceAction.OpenPermittedApp ->
                action.appId.matches(Regex("^[a-zA-Z0-9._-]{1,80}$"))
            is DeviceAction.FindPermittedFiles ->
                action.rootId.matches(Regex("^[a-zA-Z0-9._-]{1,80}$")) &&
                    action.query.isNotBlank() && action.query.length <= 120
            DeviceAction.LockDesktop, DeviceAction.DisplayDesktopTaskStatus,
            DeviceAction.DisplayMobileTaskStatus -> true
            is DeviceAction.CreateTimer ->
                action.durationSeconds in 1..86_400 && action.label.length <= 80
            is DeviceAction.ScheduleAlarm ->
                action.atEpochMillis > nowEpochMillis && action.label.isNotBlank() &&
                    action.label.length <= 80
            is DeviceAction.UpsertTask ->
                action.task.userId == authenticatedUserId &&
                    action.task.id.isNotBlank() &&
                    action.task.title.isNotBlank() &&
                    action.task.title.length <= 200 &&
                    action.task.description.length <= 4_000 &&
                    action.task.notes.length <= 4_000 &&
                    action.task.progressPercent in 0..100 &&
                    action.task.importance in 1..5 &&
                    (action.task.estimatedDurationMinutes == null ||
                        action.task.estimatedDurationMinutes in 1..10_080) &&
                    action.task.actualDurationMinutes >= 0 &&
                    action.task.dependencyIds.size <= 100 &&
                    action.task.dependencyIds.distinct().size == action.task.dependencyIds.size &&
                    action.task.timeZoneId.isNotBlank() &&
                    action.task.timeZoneId.length <= 100 &&
                    action.task.createdAtEpochMillis <= action.task.updatedAtEpochMillis &&
                    action.task.revision >= 0
        }
        return if (actionValid) CommandValidation.Valid
        else CommandValidation.Invalid("action_arguments_invalid")
    }

    fun isVerifiedSuccess(result: DeviceCommandResult): Boolean =
        result.status == CommandStatus.VERIFIED &&
            result.verified &&
            result.completedAtEpochMillis != null &&
            result.detailCode.isNotBlank()
}
