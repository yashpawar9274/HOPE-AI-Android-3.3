package com.jarvis.assistant.task

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey

object TaskStatus {
    const val INBOX = "INBOX"
    const val PLANNED = "PLANNED"
    const val IN_PROGRESS = "IN_PROGRESS"
    const val WAITING = "WAITING"
    const val COMPLETED = "COMPLETED"
    const val CANCELLED = "CANCELLED"
    const val OVERDUE = "OVERDUE"

    val values = setOf(INBOX, PLANNED, IN_PROGRESS, WAITING, COMPLETED, CANCELLED, OVERDUE)
}

object TaskPriority {
    const val CRITICAL = "CRITICAL"
    const val HIGH = "HIGH"
    const val MEDIUM = "MEDIUM"
    const val LOW = "LOW"

    val values = setOf(CRITICAL, HIGH, MEDIUM, LOW)
}

@Entity(
    tableName = "hope_tasks",
    indices = [
        Index("ownerUid"),
        Index("status"),
        Index("deadlineAtMillis"),
        Index("parentTaskId")
    ],
    foreignKeys = [
        ForeignKey(
            entity = TaskEntity::class,
            parentColumns = ["id"],
            childColumns = ["parentTaskId"],
            onDelete = ForeignKey.RESTRICT
        )
    ]
)
data class TaskEntity(
    @PrimaryKey val id: String,
    val ownerUid: String,
    val title: String,
    val description: String = "",
    val category: String = "General",
    val priority: String = TaskPriority.MEDIUM,
    val startAtMillis: Long? = null,
    val deadlineAtMillis: Long? = null,
    val estimatedDurationMinutes: Int? = null,
    val actualDurationMinutes: Int = 0,
    val status: String = TaskStatus.INBOX,
    val progressPercent: Int = 0,
    val recurrence: String = "NONE",
    val timeZoneId: String = java.time.ZoneId.systemDefault().id,
    val reminderAtMillis: Long? = null,
    val notes: String = "",
    val importance: Int = 3,
    val parentTaskId: String? = null,
    val createdAtMillis: Long = System.currentTimeMillis(),
    val updatedAtMillis: Long = System.currentTimeMillis()
)

@Entity(
    tableName = "hope_task_dependencies",
    primaryKeys = ["ownerUid", "taskId", "dependsOnTaskId"],
    indices = [Index("taskId"), Index("dependsOnTaskId")],
    foreignKeys = [
        ForeignKey(
            entity = TaskEntity::class,
            parentColumns = ["id"],
            childColumns = ["taskId"],
            onDelete = ForeignKey.CASCADE
        ),
        ForeignKey(
            entity = TaskEntity::class,
            parentColumns = ["id"],
            childColumns = ["dependsOnTaskId"],
            onDelete = ForeignKey.CASCADE
        )
    ]
)
data class TaskDependencyEntity(
    val ownerUid: String,
    val taskId: String,
    val dependsOnTaskId: String
)
