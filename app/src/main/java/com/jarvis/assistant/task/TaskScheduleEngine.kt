package com.jarvis.assistant.task

import java.time.LocalDate
import java.time.ZoneId

data class BusyInterval(
    val startAtMillis: Long,
    val endAtMillis: Long,
    val label: String
)

data class TaskScheduleConflict(
    val task: TaskEntity,
    val overlappingLabel: String,
    val startAtMillis: Long,
    val endAtMillis: Long
)

data class ProposedTaskSlot(
    val task: TaskEntity,
    val startAtMillis: Long,
    val endAtMillis: Long,
    val reason: String
)

data class DailyTaskPlan(
    val date: LocalDate,
    val scheduled: List<ProposedTaskSlot>,
    val conflicts: List<TaskScheduleConflict>,
    val unscheduled: List<TaskEntity>
)

object TaskScheduleEngine {
    fun planDay(
        tasks: List<TaskEntity>,
        date: LocalDate,
        zone: ZoneId,
        busyIntervals: List<BusyInterval> = emptyList(),
        dependenciesByTask: Map<String, List<String>> = emptyMap(),
        nowMillis: Long = System.currentTimeMillis(),
        workdayStartHour: Int = 9,
        workdayEndHour: Int = 18
    ): DailyTaskPlan {
        require(workdayStartHour in 0..23 && workdayEndHour in 1..24 && workdayStartHour < workdayEndHour) {
            "The workday range is invalid."
        }
        val dayStart = date.atTime(workdayStartHour, 0).atZone(zone).toInstant().toEpochMilli()
        val dayEnd = date.atTime(workdayEndHour % 24, 0).atZone(zone)
            .let { if (workdayEndHour == 24) date.plusDays(1).atStartOfDay(zone) else it }
            .toInstant().toEpochMilli()
        val occupied = busyIntervals
            .filter { it.endAtMillis > it.startAtMillis }
            .map { it.startAtMillis to it.endAtMillis }
            .toMutableList()
        val conflicts = mutableListOf<TaskScheduleConflict>()
        val fixedTasks = tasks.filter {
            it.startAtMillis != null &&
                it.status in ACTIVE_STATUSES
        }
        fixedTasks.forEach { task ->
            val start = task.startAtMillis ?: return@forEach
            val end = start + (task.estimatedDurationMinutes ?: DEFAULT_DURATION_MINUTES) * MINUTE_MS
            busyIntervals.firstOrNull { overlaps(start, end, it.startAtMillis, it.endAtMillis) }
                ?.let { conflicts += TaskScheduleConflict(task, it.label, start, end) }
            fixedTasks.firstOrNull { other ->
                other.id != task.id &&
                    other.startAtMillis?.let { otherStart ->
                        val otherEnd = otherStart +
                            (other.estimatedDurationMinutes ?: DEFAULT_DURATION_MINUTES) * MINUTE_MS
                        overlaps(start, end, otherStart, otherEnd)
                    } == true
            }?.let { other ->
                conflicts += TaskScheduleConflict(task, other.title, start, end)
            }
            occupied += start to end
        }

        var cursor = if (date == LocalDate.now(zone)) maxOf(dayStart, nowMillis) else dayStart
        val ready = TaskPriorityEngine.rank(tasks, dependenciesByTask, nowMillis)
            .filter { ranked ->
                ranked.task.status in ACTIVE_STATUSES &&
                    dependenciesByTask[ranked.task.id].orEmpty().all { dependencyId ->
                        tasks.firstOrNull { it.id == dependencyId }?.status == TaskStatus.COMPLETED
                    }
            }
        val scheduled = mutableListOf<ProposedTaskSlot>()
        val unscheduled = mutableListOf<TaskEntity>()
        ready.filter { it.task.startAtMillis == null || it.task.startAtMillis !in dayStart until dayEnd }
            .forEach { ranked ->
                val task = ranked.task
                val duration = (task.estimatedDurationMinutes ?: DEFAULT_DURATION_MINUTES) * MINUTE_MS
                val slotStart = findSlot(cursor, dayEnd, duration, occupied)
                if (slotStart == null || task.deadlineAtMillis?.let { slotStart + duration > it } == true) {
                    unscheduled += task
                } else {
                    val slotEnd = slotStart + duration
                    scheduled += ProposedTaskSlot(task, slotStart, slotEnd, ranked.reason)
                    occupied += slotStart to slotEnd
                    cursor = slotEnd
                }
            }
        return DailyTaskPlan(date, scheduled, conflicts, unscheduled)
    }

    private fun findSlot(
        startAtMillis: Long,
        endAtMillis: Long,
        durationMillis: Long,
        occupied: List<Pair<Long, Long>>
    ): Long? {
        var cursor = startAtMillis
        val intervals = occupied.sortedBy(Pair<Long, Long>::first)
        while (cursor + durationMillis <= endAtMillis) {
            val overlap = intervals.firstOrNull { overlaps(cursor, cursor + durationMillis, it.first, it.second) }
            if (overlap == null) return cursor
            cursor = maxOf(cursor, overlap.second)
        }
        return null
    }

    private fun overlaps(start: Long, end: Long, otherStart: Long, otherEnd: Long): Boolean =
        start < otherEnd && end > otherStart

    private val ACTIVE_STATUSES = setOf(
        TaskStatus.INBOX,
        TaskStatus.PLANNED,
        TaskStatus.IN_PROGRESS,
        TaskStatus.OVERDUE
    )
    private const val DEFAULT_DURATION_MINUTES = 30
    private const val MINUTE_MS = 60_000L
}
