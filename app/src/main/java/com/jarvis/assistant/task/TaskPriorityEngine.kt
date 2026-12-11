package com.jarvis.assistant.task

data class RankedTask(
    val task: TaskEntity,
    val score: Int,
    val reason: String
)

object TaskPriorityEngine {
    fun rank(
        tasks: List<TaskEntity>,
        dependenciesByTask: Map<String, List<String>> = emptyMap(),
        nowMillis: Long = System.currentTimeMillis()
    ): List<RankedTask> {
        val byId = tasks.associateBy(TaskEntity::id)
        val eligible = tasks.filter {
            it.status in setOf(TaskStatus.INBOX, TaskStatus.PLANNED, TaskStatus.IN_PROGRESS, TaskStatus.OVERDUE)
        }
        return eligible.map { task ->
            val blockers = dependenciesByTask[task.id].orEmpty()
                .mapNotNull(byId::get)
                .filter { it.status != TaskStatus.COMPLETED }
            val priorityScore = when (task.priority) {
                TaskPriority.CRITICAL -> 100
                TaskPriority.HIGH -> 70
                TaskPriority.MEDIUM -> 40
                else -> 15
            }
            val deadlineHours = task.deadlineAtMillis?.let { (it - nowMillis) / 3_600_000L }
            val deadlineScore = when {
                task.status == TaskStatus.OVERDUE || deadlineHours != null && deadlineHours < 0 -> 60
                deadlineHours == null -> 0
                deadlineHours <= 24 -> 45
                deadlineHours <= 72 -> 30
                deadlineHours <= 168 -> 15
                else -> 0
            }
            val importanceScore = task.importance.coerceIn(0, 5) * 4
            val score = if (blockers.isEmpty()) {
                priorityScore + deadlineScore + importanceScore
            } else {
                -1_000
            }
            val reason = when {
                blockers.isNotEmpty() -> "Blocked by ${blockers.joinToString { it.title }}."
                task.status == TaskStatus.OVERDUE || deadlineHours != null && deadlineHours < 0 ->
                    "This task is overdue; its saved priority remains ${task.priority.lowercase()}."
                deadlineHours != null && deadlineHours <= 24 ->
                    "Its deadline is within 24 hours and its saved priority is ${task.priority.lowercase()}."
                task.priority == TaskPriority.CRITICAL || task.priority == TaskPriority.HIGH ->
                    "Its saved priority is ${task.priority.lowercase()}."
                else -> "It is ready to work on and has no blocking dependency."
            }
            RankedTask(task, score, reason)
        }.sortedWith(
            compareByDescending<RankedTask> { it.score }
                .thenBy { it.task.deadlineAtMillis ?: Long.MAX_VALUE }
                .thenBy { it.task.createdAtMillis }
        )
    }
}
