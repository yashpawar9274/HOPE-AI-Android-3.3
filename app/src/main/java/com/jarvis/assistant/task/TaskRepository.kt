package com.jarvis.assistant.task

import android.content.Context
import androidx.room.withTransaction
import com.jarvis.assistant.reminder.ReminderManager
import java.time.LocalDate
import java.time.ZoneId
import java.util.UUID
import kotlinx.coroutines.flow.Flow

class TaskRepository(
    context: Context,
    private val ownerUid: String
) {
    private val appContext = context.applicationContext
    private val database = TaskDatabase.get(appContext)
    private val dao = database.taskDao()
    private val reminders = ReminderManager(appContext)

    init {
        require(ownerUid.isNotBlank()) { "A signed-in task owner is required." }
    }

    fun observeTasks(): Flow<List<TaskEntity>> = dao.observeTasks(ownerUid)

    suspend fun list(
        status: String? = null,
        priority: String? = null,
        query: String = ""
    ): List<TaskEntity> {
        val matching = if (query.isBlank()) dao.getTasks(ownerUid) else dao.search(ownerUid, query.trim())
        return matching.filter { task ->
            (status == null || task.status == status) &&
                (priority == null || task.priority == priority)
        }
    }

    suspend fun get(taskId: String): TaskEntity? = dao.getTask(ownerUid, taskId)

    suspend fun upsertExternal(
        taskId: String,
        title: String,
        description: String,
        priority: String,
        deadlineAtMillis: Long?
    ): TaskEntity {
        require(runCatching { UUID.fromString(taskId) }.isSuccess) {
            "External task ID must be a UUID."
        }
        require(title.isNotBlank() && title.length <= 200) { "Task title is invalid." }
        require(description.length <= 4_000) { "Task description is too long." }
        require(priority in TaskPriority.values) { "Task priority is unsupported." }
        require(deadlineAtMillis == null || deadlineAtMillis > System.currentTimeMillis()) {
            "Task deadline must be in the future."
        }

        val now = System.currentTimeMillis()
        val task = TaskEntity(
            id = taskId,
            ownerUid = ownerUid,
            title = title.trim(),
            description = description.trim(),
            priority = priority,
            deadlineAtMillis = deadlineAtMillis,
            status = TaskStatus.INBOX,
            createdAtMillis = now,
            updatedAtMillis = now
        )
        return database.withTransaction {
            val existing = dao.getTaskById(taskId)
            if (existing != null) {
                require(existing.ownerUid == ownerUid) {
                    "External task ID belongs to another account."
                }
                require(
                    existing.title == task.title &&
                        existing.description == task.description &&
                        existing.priority == task.priority &&
                        existing.deadlineAtMillis == task.deadlineAtMillis
                ) {
                    "An existing task with this ID has different contents."
                }
                existing
            } else {
                dao.upsert(task)
                task
            }
        }
    }

    suspend fun dependencies(taskId: String): List<String> = dao.getDependencies(ownerUid, taskId)

    suspend fun create(
        title: String,
        description: String = "",
        category: String = "General",
        priority: String = TaskPriority.MEDIUM,
        startAtMillis: Long? = null,
        deadlineAtMillis: Long? = null,
        estimatedDurationMinutes: Int? = null,
        recurrence: String = "NONE",
        timeZoneId: String = ZoneId.systemDefault().id,
        reminderAtMillis: Long? = null,
        notes: String = "",
        importance: Int = 3,
        parentTaskId: String? = null,
        dependencies: List<String> = emptyList()
    ): TaskEntity {
        val now = System.currentTimeMillis()
        val task = TaskEntity(
            id = UUID.randomUUID().toString(),
            ownerUid = ownerUid,
            title = title.trim(),
            description = description.trim(),
            category = category.trim().ifBlank { "General" },
            priority = priority,
            startAtMillis = startAtMillis,
            deadlineAtMillis = deadlineAtMillis,
            estimatedDurationMinutes = estimatedDurationMinutes,
            recurrence = recurrence,
            timeZoneId = timeZoneId,
            reminderAtMillis = reminderAtMillis,
            notes = notes.trim(),
            importance = importance,
            parentTaskId = parentTaskId,
            createdAtMillis = now,
            updatedAtMillis = now
        )
        save(task, dependencies)
        return task
    }

    suspend fun save(task: TaskEntity) {
        save(task, dao.getDependencies(ownerUid, task.id))
    }

    suspend fun save(task: TaskEntity, dependencies: List<String>) {
        validate(task)
        require(task.ownerUid == ownerUid) { "Task belongs to another account." }
        require(task.parentTaskId != task.id) { "A task cannot be its own parent." }
        require(task.parentTaskId == null || dao.getTask(ownerUid, task.parentTaskId) != null) {
            "The parent task does not exist in this account."
        }
        require(dependencies.none { it == task.id }) { "A task cannot depend on itself." }
        require(dependencies.distinct().size == dependencies.size) { "Duplicate task dependencies are not allowed." }
        dependencies.forEach { dependencyId ->
            require(dao.getTask(ownerUid, dependencyId) != null) {
                "A dependency does not exist in this account."
            }
        }
        require(!wouldCreateDependencyCycle(task.id, dependencies)) {
            "This dependency would create a task cycle."
        }

        database.withTransaction {
            dao.upsert(task.copy(updatedAtMillis = System.currentTimeMillis()))
            dao.deleteDependencies(ownerUid, task.id)
            dao.insertDependencies(dependencies.map {
                TaskDependencyEntity(ownerUid, task.id, it)
            })
        }
        if (task.status in setOf(TaskStatus.COMPLETED, TaskStatus.CANCELLED) ||
            task.reminderAtMillis == null ||
            task.reminderAtMillis <= System.currentTimeMillis()
        ) {
            reminders.cancelTaskReminders(task.id)
        } else {
            reminders.scheduleTaskReminder(task.id, task.title, task.reminderAtMillis)
        }
    }

    suspend fun updateProgress(taskId: String, progressPercent: Int): TaskEntity {
        require(progressPercent in 0..100) { "Progress must be between 0 and 100 percent." }
        val current = dao.getTask(ownerUid, taskId) ?: error("Task was not found.")
        require(current.status !in setOf(TaskStatus.COMPLETED, TaskStatus.CANCELLED)) {
            "Completed or cancelled tasks cannot be edited."
        }
        val status = if (progressPercent > 0) TaskStatus.IN_PROGRESS else current.status
        return current.copy(
            progressPercent = progressPercent,
            status = status,
            updatedAtMillis = System.currentTimeMillis()
        ).also { dao.upsert(it) }
    }

    suspend fun setStatus(taskId: String, status: String): TaskEntity {
        require(status in TaskStatus.values) { "Task status is unsupported." }
        val current = dao.getTask(ownerUid, taskId) ?: error("Task was not found.")
        if (status == TaskStatus.COMPLETED) {
            val unfinishedSubtasks = dao.getSubtasks(ownerUid, taskId)
                .filter { it.status != TaskStatus.COMPLETED && it.status != TaskStatus.CANCELLED }
            require(unfinishedSubtasks.isEmpty()) {
                "Complete or cancel all subtasks before completing this task."
            }
            val blockers = dao.getDependencies(ownerUid, taskId)
                .mapNotNull { dao.getTask(ownerUid, it) }
                .filter { it.status != TaskStatus.COMPLETED }
            require(blockers.isEmpty()) {
                "Complete blocking tasks before completing this task."
            }
        }
        val updated = current.copy(
            status = status,
            progressPercent = if (status == TaskStatus.COMPLETED) 100 else current.progressPercent,
            updatedAtMillis = System.currentTimeMillis()
        )
        val createNextRecurrence = status == TaskStatus.COMPLETED &&
            current.status != TaskStatus.COMPLETED &&
            current.recurrence != "NONE"
        val nextOccurrence = if (createNextRecurrence) nextRecurringTask(updated) else null
        database.withTransaction {
            dao.upsert(updated)
            if (nextOccurrence != null) dao.upsert(nextOccurrence)
        }
        if (status in setOf(TaskStatus.COMPLETED, TaskStatus.CANCELLED)) {
            reminders.cancelTaskReminders(taskId)
        }
        if (nextOccurrence?.reminderAtMillis?.let { it > System.currentTimeMillis() } == true) {
            reminders.scheduleTaskReminder(
                nextOccurrence.id,
                nextOccurrence.title,
                nextOccurrence.reminderAtMillis!!
            )
        }
        return updated
    }

    suspend fun delete(taskId: String): Boolean {
        require(dao.getSubtasks(ownerUid, taskId).isEmpty()) {
            "Move or delete subtasks before deleting their parent task."
        }
        val deleted = dao.delete(ownerUid, taskId) > 0
        if (deleted) reminders.cancelTaskReminders(taskId)
        return deleted
    }

    suspend fun rankedTasks(nowMillis: Long = System.currentTimeMillis()): List<RankedTask> {
        val tasks = dao.getTasks(ownerUid)
        val dependencies = tasks.associate { task ->
            task.id to dao.getDependencies(ownerUid, task.id)
        }
        return TaskPriorityEngine.rank(tasks, dependencies, nowMillis)
    }

    suspend fun planDay(
        date: LocalDate,
        zone: ZoneId,
        busyIntervals: List<BusyInterval> = emptyList(),
        nowMillis: Long = System.currentTimeMillis()
    ): DailyTaskPlan {
        val tasks = dao.getTasks(ownerUid)
        val dependencies = tasks.associate { task ->
            task.id to dao.getDependencies(ownerUid, task.id)
        }
        return TaskScheduleEngine.planDay(tasks, date, zone, busyIntervals, dependencies, nowMillis)
    }

    suspend fun applyPlan(plan: DailyTaskPlan) {
        database.withTransaction {
            plan.scheduled.forEach { slot ->
                val current = dao.getTask(ownerUid, slot.task.id) ?: return@forEach
                if (current.status !in setOf(TaskStatus.COMPLETED, TaskStatus.CANCELLED)) {
                    dao.upsert(
                        current.copy(
                            startAtMillis = slot.startAtMillis,
                            status = TaskStatus.PLANNED,
                            updatedAtMillis = System.currentTimeMillis()
                        )
                    )
                }
            }
        }
    }

    private suspend fun wouldCreateDependencyCycle(taskId: String, newDependencies: List<String>): Boolean {
        val visited = mutableSetOf<String>()
        suspend fun reachesTarget(current: String): Boolean {
            if (current == taskId) return true
            if (!visited.add(current)) return false
            return dao.getDependencies(ownerUid, current).any { reachesTarget(it) }
        }
        return newDependencies.any { reachesTarget(it) }
    }

    private fun nextRecurringTask(completed: TaskEntity): TaskEntity {
        val zone = runCatching { ZoneId.of(completed.timeZoneId) }.getOrElse { ZoneId.systemDefault() }
        fun nextTime(millis: Long?): Long? = millis?.let { timestamp ->
            val local = java.time.Instant.ofEpochMilli(timestamp).atZone(zone)
            val next = when (completed.recurrence) {
                "DAILY" -> local.plusDays(1)
                "WEEKLY" -> local.plusWeeks(1)
                "MONTHLY" -> local.plusMonths(1)
                else -> error("Unsupported recurrence.")
            }
            next.toInstant().toEpochMilli()
        }
        val start = nextTime(completed.startAtMillis)
        val deadline = nextTime(completed.deadlineAtMillis)
        val reminder = nextTime(completed.reminderAtMillis)
        val occurrenceKey = "${completed.id}:${start ?: 0L}:${deadline ?: 0L}"
        val id = UUID.nameUUIDFromBytes(occurrenceKey.toByteArray(Charsets.UTF_8)).toString()
        val now = System.currentTimeMillis()
        return completed.copy(
            id = id,
            startAtMillis = start,
            deadlineAtMillis = deadline,
            reminderAtMillis = reminder,
            status = if (start == null) TaskStatus.INBOX else TaskStatus.PLANNED,
            progressPercent = 0,
            actualDurationMinutes = 0,
            createdAtMillis = now,
            updatedAtMillis = now
        )
    }

    private fun validate(task: TaskEntity) {
        require(task.title.isNotBlank() && task.title.length <= 200) {
            "Task title must contain 1 to 200 characters."
        }
        require(task.description.length <= 4_000 && task.notes.length <= 4_000) {
            "Task description and notes must be 4,000 characters or fewer."
        }
        require(task.category.length <= 80) { "Task category must be 80 characters or fewer." }
        require(task.priority in TaskPriority.values) { "Task priority is unsupported." }
        require(task.status in TaskStatus.values) { "Task status is unsupported." }
        require(task.progressPercent in 0..100) { "Progress must be between 0 and 100 percent." }
        require(task.importance in 0..5) { "Task importance must be between 0 and 5." }
        require(task.estimatedDurationMinutes == null || task.estimatedDurationMinutes in 1..100_800) {
            "Estimated duration must be between 1 minute and 70 days."
        }
        require(task.actualDurationMinutes >= 0) { "Actual duration cannot be negative." }
        require(task.startAtMillis == null || task.deadlineAtMillis == null ||
            task.deadlineAtMillis >= task.startAtMillis
        ) { "Task deadline must not be before its scheduled start." }
        require(task.recurrence in RECURRENCES) { "Task recurrence is unsupported." }
    }

    private companion object {
        val RECURRENCES = setOf("NONE", "DAILY", "WEEKLY", "MONTHLY")
    }
}
