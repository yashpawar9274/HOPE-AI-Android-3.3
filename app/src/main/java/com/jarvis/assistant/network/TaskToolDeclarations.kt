package com.jarvis.assistant.network

import org.json.JSONArray
import org.json.JSONObject

object TaskToolDeclarations {
    fun addTo(declarations: JSONArray) {
        declarations.put(
            JSONObject().apply {
                put("name", "manage_tasks")
                put(
                    "description",
                    "Create and manage the user's persistent HOPE tasks. Understand Hindi, English, and Hinglish, but send dates as ISO-8601 values with the device timezone. Require a clear title to create; if date/time is ambiguous, ask one short clarification instead of guessing. Use list/prioritize/plan_day only when requested. A plan is a proposal unless apply=true and the user explicitly asked to schedule tasks. Never change an existing deadline or priority without explicit instruction. Deletion requires a separate confirmation turn."
                )
                put("parameters", JSONObject().apply {
                    put("type", "OBJECT")
                    put("properties", JSONObject().apply {
                        put("action", string("create, list, update, complete, progress, delete, add_subtask, prioritize, or plan_day"))
                        put("task_id", string("Existing task UUID, required for update/complete/progress/delete"))
                        put("title", string("Task title"))
                        put("description", string("Optional description"))
                        put("category", string("Optional task category"))
                        put("priority", string("CRITICAL, HIGH, MEDIUM, or LOW"))
                        put("start_at", string("Optional ISO-8601 scheduled start with timezone"))
                        put("deadline_at", string("Optional ISO-8601 deadline with timezone"))
                        put("reminder_at", string("Optional ISO-8601 reminder time with timezone"))
                        put("estimated_duration_minutes", integer("Estimated task length in minutes"))
                        put("actual_duration_minutes", integer("Actual time spent in minutes"))
                        put("status", string("INBOX, PLANNED, IN_PROGRESS, WAITING, COMPLETED, CANCELLED, or OVERDUE"))
                        put("progress_percent", integer("Progress from 0 to 100"))
                        put("recurrence", string("NONE, DAILY, WEEKLY, or MONTHLY"))
                        put("importance", integer("User-defined importance from 0 to 5"))
                        put("notes", string("Optional task notes"))
                        put("parent_task_id", string("Parent task UUID for a subtask"))
                        put("depends_on_task_ids", stringArray("Task UUIDs that must be completed first"))
                        put("query", string("Optional search phrase"))
                        put("status_filter", string("Optional status filter"))
                        put("priority_filter", string("Optional priority filter"))
                        put("date", string("Planning date as YYYY-MM-DD"))
                        put("apply", boolean("Apply the generated schedule only when explicitly requested"))
                        put("confirmed", boolean("True only after explicit deletion confirmation in a later user turn"))
                    })
                    put("required", JSONArray().put("action"))
                })
            }
        )
    }

    private fun string(description: String) = JSONObject()
        .put("type", "STRING")
        .put("description", description)

    private fun integer(description: String) = JSONObject()
        .put("type", "INTEGER")
        .put("description", description)

    private fun boolean(description: String) = JSONObject()
        .put("type", "BOOLEAN")
        .put("description", description)

    private fun stringArray(description: String) = JSONObject()
        .put("type", "ARRAY")
        .put("description", description)
        .put("items", JSONObject().put("type", "STRING"))
}
