package com.jarvis.assistant.task

import android.content.Context
import android.util.Log
import com.jarvis.assistant.calendar.CalendarManager
import com.jarvis.assistant.time.TimeCommandParser
import java.time.LocalDate
import java.time.ZoneId
import java.util.Locale
import java.util.concurrent.ConcurrentHashMap
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import org.json.JSONArray
import org.json.JSONObject

class TaskToolHandler(
    context: Context,
    ownerUid: String
) {
    private val appContext = context.applicationContext
    private val repository = TaskRepository(appContext, ownerUid)
    private val calendarManager = CalendarManager(appContext)

    suspend fun execute(args: JSONObject, userTurnText: String): JSONObject = withContext(Dispatchers.IO) {
        try {
            when (args.optString("action").lowercase(Locale.ROOT)) {
                "create" -> create(args)
                "list" -> list(args)
                "update" -> update(args)
                "complete" -> setStatus(args, TaskStatus.COMPLETED)
                "progress" -> updateProgress(args)
                "delete" -> delete(args, userTurnText)
                "add_subtask" -> addSubtask(args)
                "prioritize" -> prioritize()
                "plan_day" -> planDay(args)
                else -> failure("Unsupported task action.")
            }
        } catch (error: CancellationException) {
            throw error
        } catch (error: Exception) {
            Log.e(TAG, "Task action failed.", error)
            failure(error.message ?: "Task action failed.")
        }
    }

    private suspend fun create(args: JSONObject, parentTaskId: String? = null): JSONObject {
        val title = args.optString("title").trim()
        if (title.isBlank()) return clarification("What should the task be called?")
        val timeValues = parseTimes(args) ?: return clarification("Please clarify the task date or time.")
        val task = repository.create(
            title = title,
            description = args.optString("description"),
            category = args.optString("category", "General"),
            priority = normalizePriority(args.optString("priority", TaskPriority.MEDIUM)),
            startAtMillis = timeValues.start,
            deadlineAtMillis = timeValues.deadline,
            estimatedDurationMinutes = args.optInt("estimated_duration_minutes").takeIf { args.has("estimated_duration_minutes") },
            recurrence = args.optString("recurrence", "NONE").uppercase(Locale.ROOT),
            timeZoneId = ZoneId.systemDefault().id,
            reminderAtMillis = timeValues.reminder,
            notes = args.optString("notes"),
            importance = args.optInt("importance", 3),
            parentTaskId = parentTaskId ?: args.optString("parent_task_id").takeIf(String::isNotBlank),
            dependencies = readStringArray(args.optJSONArray("depends_on_task_ids"))
        )
        return JSONObject().apply {
            put("success", true)
            put("task", serialize(task))
            put("message", "Task saved.")
        }
    }

    private suspend fun addSubtask(args: JSONObject): JSONObject {
        val parentId = args.optString("parent_task_id").takeIf(String::isNotBlank)
            ?: return clarification("Which parent task should this subtask belong to?")
        if (repository.get(parentId) == null) return failure("The parent task was not found.")
        return create(args, parentId)
    }

    private suspend fun list(args: JSONObject): JSONObject {
        val status = args.optString("status_filter").uppercase(Locale.ROOT)
            .takeIf(String::isNotBlank)?.let(::normalizeStatus)
        val priority = args.optString("priority_filter").uppercase(Locale.ROOT)
            .takeIf(String::isNotBlank)?.let(::normalizePriority)
        val tasks = repository.list(status, priority, args.optString("query"))
        return JSONObject().apply {
            put("success", true)
            put("count", tasks.size)
            put("tasks", serializeAll(tasks))
        }
    }

    private suspend fun update(args: JSONObject): JSONObject {
        val taskId = args.optString("task_id").takeIf(String::isNotBlank)
            ?: return clarification("Which task should I update?")
        val current = repository.get(taskId) ?: return failure("Task was not found.")
        val times = parseTimes(args, current) ?: return clarification("Please clarify the replacement date or time.")
        val dependencies = if (args.has("depends_on_task_ids")) {
            readStringArray(args.optJSONArray("depends_on_task_ids"))
        } else repository.dependencies(taskId)
        val updated = current.copy(
            title = args.optString("title").takeIf { args.has("title") } ?: current.title,
            description = args.optString("description").takeIf { args.has("description") } ?: current.description,
            category = args.optString("category").takeIf { args.has("category") } ?: current.category,
            priority = if (args.has("priority")) normalizePriority(args.optString("priority")) else current.priority,
            startAtMillis = times.start,
            deadlineAtMillis = times.deadline,
            reminderAtMillis = times.reminder,
            estimatedDurationMinutes = if (args.has("estimated_duration_minutes")) {
                args.optInt("estimated_duration_minutes", -1).takeIf { it > 0 }
            } else current.estimatedDurationMinutes,
            actualDurationMinutes = if (args.has("actual_duration_minutes")) {
                args.optInt("actual_duration_minutes", -1)
            } else current.actualDurationMinutes,
            status = if (args.has("status")) normalizeStatus(args.optString("status")) else current.status,
            progressPercent = if (args.has("progress_percent")) {
                args.optInt("progress_percent", -1)
            } else current.progressPercent,
            recurrence = args.optString("recurrence").takeIf { args.has("recurrence") }
                ?.uppercase(Locale.ROOT) ?: current.recurrence,
            importance = if (args.has("importance")) args.optInt("importance", -1) else current.importance,
            notes = args.optString("notes").takeIf { args.has("notes") } ?: current.notes
        )
        repository.save(updated, dependencies)
        return JSONObject().put("success", true).put("task", serialize(updated)).put("message", "Task updated.")
    }

    private suspend fun setStatus(args: JSONObject, status: String): JSONObject {
        val taskId = args.optString("task_id").takeIf(String::isNotBlank)
            ?: return clarification("Which task should I complete?")
        val updated = repository.setStatus(taskId, status)
        return JSONObject().put("success", true).put("task", serialize(updated)).put("message", "Task marked ${status.lowercase()}.")
    }

    private suspend fun updateProgress(args: JSONObject): JSONObject {
        val taskId = args.optString("task_id").takeIf(String::isNotBlank)
            ?: return clarification("Which task's progress should I update?")
        if (!args.has("progress_percent")) return clarification("What progress percentage should I record?")
        val updated = repository.updateProgress(taskId, args.optInt("progress_percent", -1))
        return JSONObject().put("success", true).put("task", serialize(updated)).put("message", "Task progress updated.")
    }

    private suspend fun delete(args: JSONObject, userTurnText: String): JSONObject {
        val taskId = args.optString("task_id").takeIf(String::isNotBlank)
            ?: return clarification("Which task should I delete?")
        val task = repository.get(taskId) ?: return failure("Task was not found.")
        val key = task.ownerUid + ":" + task.id
        if (!args.optBoolean("confirmed", false)) {
            if (userTurnText.isNotBlank()) pendingDeletes[key] = PendingDelete(userTurnText, System.currentTimeMillis())
            return JSONObject().apply {
                put("success", false)
                put("requires_confirmation", true)
                put("task_title", task.title)
                put("message", "Ask the user to confirm deleting “${task.title}”. Nothing has been deleted.")
            }
        }
        val pending = pendingDeletes[key]
            ?: return failure("Deletion was not confirmed after the task details were shown.")
        if (System.currentTimeMillis() - pending.createdAtMillis > CONFIRMATION_WINDOW_MS ||
            userTurnText.isBlank() ||
            userTurnText.trim().equals(pending.requestText.trim(), ignoreCase = true) ||
            !isExplicitAffirmative(userTurnText)
        ) {
            pendingDeletes.remove(key)
            return failure("A clear confirmation in a later message is required; the task was not deleted.")
        }
        pendingDeletes.remove(key, pending)
        val deleted = repository.delete(taskId)
        return JSONObject().put("success", deleted).put(
            "message",
            if (deleted) "Task deleted." else "Task was already removed."
        )
    }

    private suspend fun prioritize(): JSONObject {
        val ranked = repository.rankedTasks()
        return JSONObject().apply {
            put("success", true)
            put("tasks", JSONArray().apply {
                ranked.take(20).forEach { item ->
                    put(serialize(item.task).put("priority_score", item.score).put("recommendation", item.reason))
                }
            })
            put("message", ranked.firstOrNull { it.score >= 0 }?.let {
                "Recommended next: ${it.task.title}. ${it.reason}"
            } ?: "There are no unblocked tasks ready to start.")
        }
    }

    private suspend fun planDay(args: JSONObject): JSONObject {
        val date = try {
            args.optString("date").takeIf(String::isNotBlank)?.let(LocalDate::parse) ?: LocalDate.now()
        } catch (_: Exception) {
            return clarification("Which date should I plan? Please give a clear date.")
        }
        val zone = ZoneId.systemDefault()
        val start = date.atStartOfDay(zone).toInstant().toEpochMilli()
        val end = date.plusDays(1).atStartOfDay(zone).toInstant().toEpochMilli()
        val busy = if (calendarManager.hasReadPermission()) {
            calendarManager.events(start, end).map {
                BusyInterval(it.startAtMillis, it.endAtMillis, it.title.ifBlank { "Calendar event" })
            }
        } else emptyList()
        val plan = repository.planDay(date, zone, busy)
        if (args.optBoolean("apply", false)) repository.applyPlan(plan)
        return JSONObject().apply {
            put("success", true)
            put("applied", args.optBoolean("apply", false))
            put("date", date.toString())
            put("tasks", JSONArray().apply {
                plan.scheduled.forEach { slot ->
                    put(
                        serialize(slot.task)
                            .put("suggested_start_at", java.time.Instant.ofEpochMilli(slot.startAtMillis).toString())
                            .put("suggested_end_at", java.time.Instant.ofEpochMilli(slot.endAtMillis).toString())
                            .put("reason", slot.reason)
                    )
                }
            })
            put("conflicts", JSONArray().apply {
                plan.conflicts.forEach {
                    put(JSONObject()
                        .put("task_title", it.task.title)
                        .put("overlaps", it.overlappingLabel)
                        .put("start_at", java.time.Instant.ofEpochMilli(it.startAtMillis).toString())
                        .put("end_at", java.time.Instant.ofEpochMilli(it.endAtMillis).toString()))
                }
            })
            put("unscheduled", JSONArray().apply { plan.unscheduled.forEach { put(it.title) } })
            put(
                "message",
                if (!calendarManager.hasReadPermission()) {
                    "Plan generated from HOPE tasks only; calendar conflicts were not checked because calendar permission is missing."
                } else if (args.optBoolean("apply", false)) {
                    "The suggested schedule was saved."
                } else {
                    "Schedule proposal generated. No task schedule was changed."
                }
            )
        }
    }

    private suspend fun serializeAll(tasks: List<TaskEntity>): JSONArray =
        JSONArray().apply {
            tasks.forEach { put(serialize(it)) }
        }

    private suspend fun serialize(task: TaskEntity): JSONObject = JSONObject().apply {
        put("task_id", task.id)
        put("title", task.title)
        put("description", task.description)
        put("category", task.category)
        put("priority", task.priority)
        put("start_at", task.startAtMillis?.let(java.time.Instant::ofEpochMilli)?.toString() ?: JSONObject.NULL)
        put("deadline_at", task.deadlineAtMillis?.let(java.time.Instant::ofEpochMilli)?.toString() ?: JSONObject.NULL)
        put("estimated_duration_minutes", task.estimatedDurationMinutes ?: JSONObject.NULL)
        put("actual_duration_minutes", task.actualDurationMinutes)
        put("status", task.status)
        put("progress_percent", task.progressPercent)
        put("recurrence", task.recurrence)
        put("time_zone_id", task.timeZoneId)
        put("reminder_at", task.reminderAtMillis?.let(java.time.Instant::ofEpochMilli)?.toString() ?: JSONObject.NULL)
        put("notes", task.notes)
        put("importance", task.importance)
        put("parent_task_id", task.parentTaskId ?: JSONObject.NULL)
        put("depends_on_task_ids", JSONArray(repository.dependencies(task.id)))
        put("created_at", java.time.Instant.ofEpochMilli(task.createdAtMillis).toString())
        put("updated_at", java.time.Instant.ofEpochMilli(task.updatedAtMillis).toString())
    }

    private fun parseTimes(args: JSONObject, current: TaskEntity? = null): ParsedTimes? {
        fun read(key: String, previous: Long?): Long? {
            if (!args.has(key)) return previous
            val raw = args.optString(key).trim()
            if (raw.isEmpty()) return null
            return TimeCommandParser.parseInstantMillis(raw, ZoneId.systemDefault())
        }
        val start = read("start_at", current?.startAtMillis)
        val deadline = read("deadline_at", current?.deadlineAtMillis)
        val reminder = read("reminder_at", current?.reminderAtMillis)
        if ((args.has("start_at") && args.optString("start_at").isNotBlank() && start == null) ||
            (args.has("deadline_at") && args.optString("deadline_at").isNotBlank() && deadline == null) ||
            (args.has("reminder_at") && args.optString("reminder_at").isNotBlank() && reminder == null)
        ) return null
        return ParsedTimes(start, deadline, reminder)
    }

    private fun normalizePriority(value: String): String {
        val normalized = value.trim().uppercase(Locale.ROOT)
        require(normalized in TaskPriority.values) { "Priority must be Critical, High, Medium, or Low." }
        return normalized
    }

    private fun normalizeStatus(value: String): String {
        val normalized = value.trim().uppercase(Locale.ROOT).replace(' ', '_')
        require(normalized in TaskStatus.values) { "Task status is unsupported." }
        return normalized
    }

    private fun readStringArray(values: JSONArray?): List<String> =
        values?.let { array -> (0 until array.length()).mapNotNull { array.optString(it).takeIf(String::isNotBlank) } }
            ?: emptyList()

    private fun isExplicitAffirmative(text: String): Boolean {
        val normalized = text.trim().lowercase(Locale.ROOT)
        if (normalized.isBlank() || listOf("no", "nahi", "nahin", "cancel", "don't", "dont")
                .any { normalized == it || normalized.startsWith("$it ") }
        ) return false
        return normalized in setOf("yes", "yes please", "confirm", "confirmed", "go ahead", "delete it", "haan", "han", "theek hai") ||
            normalized.matches(Regex("^(yes|yeah|yep|sure|okay|ok|haan|han)([, ].*)?$"))
    }

    private fun clarification(message: String) = JSONObject()
        .put("success", false)
        .put("needs_clarification", true)
        .put("message", message)

    private fun failure(message: String) = JSONObject().put("success", false).put("message", message)

    private data class ParsedTimes(val start: Long?, val deadline: Long?, val reminder: Long?)
    private data class PendingDelete(val requestText: String, val createdAtMillis: Long)

    private companion object {
        const val TAG = "TaskToolHandler"
        const val CONFIRMATION_WINDOW_MS = 2 * 60 * 1000L
        val pendingDeletes = ConcurrentHashMap<String, PendingDelete>()
    }
}
