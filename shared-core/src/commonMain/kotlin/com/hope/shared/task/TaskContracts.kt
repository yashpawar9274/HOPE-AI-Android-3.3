package com.hope.shared.task

enum class SharedTaskStatus {
    INBOX,
    PLANNED,
    IN_PROGRESS,
    WAITING,
    COMPLETED,
    CANCELLED,
    OVERDUE
}

enum class SharedTaskPriority {
    CRITICAL,
    HIGH,
    MEDIUM,
    LOW
}

data class TaskRecord(
    val id: String,
    val userId: String,
    val title: String,
    val description: String = "",
    val category: String = "General",
    val priority: SharedTaskPriority = SharedTaskPriority.MEDIUM,
    val status: SharedTaskStatus = SharedTaskStatus.INBOX,
    val startAtEpochMillis: Long? = null,
    val deadlineAtEpochMillis: Long? = null,
    val estimatedDurationMinutes: Int? = null,
    val actualDurationMinutes: Int = 0,
    val progressPercent: Int = 0,
    val recurrenceRule: String? = null,
    val timeZoneId: String,
    val reminderAtEpochMillis: Long? = null,
    val parentTaskId: String? = null,
    val dependencyIds: List<String> = emptyList(),
    val notes: String = "",
    val importance: Int = 3,
    val createdAtEpochMillis: Long,
    val revision: Long = 0,
    val updatedAtEpochMillis: Long
)

data class ScheduleBlock(
    val taskId: String,
    val startsAtEpochMillis: Long,
    val endsAtEpochMillis: Long,
    val timeZoneId: String
)

data class TaskSyncMutation(
    val mutationId: String,
    val deviceId: String,
    val baseRevision: Long,
    val record: TaskRecord
)

enum class SyncConflictPolicy {
    ACCEPT_IF_BASE_REVISION_MATCHES,
    REQUIRE_USER_RESOLUTION
}
