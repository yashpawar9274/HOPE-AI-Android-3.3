package com.jarvis.assistant.task

import java.time.LocalDate
import java.time.ZoneId
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class TaskPriorityEngineTest {
    @Test
    fun deadlineAndSavedPriorityAffectRankingWithoutChangingTaskPriority() {
        val now = 1_800_000_000_000L
        val dueSoon = task("due-soon", TaskPriority.MEDIUM, now + 12 * 60 * 60 * 1000L)
        val critical = task("critical", TaskPriority.CRITICAL, now + 7 * 24 * 60 * 60 * 1000L)

        val ranked = TaskPriorityEngine.rank(listOf(dueSoon, critical), nowMillis = now)

        assertEquals(critical.id, ranked.first().task.id)
        assertEquals(TaskPriority.MEDIUM, dueSoon.priority)
    }

    @Test
    fun dependencyBlockersAreExplainedAndNotRankedAheadOfReadyTasks() {
        val blocked = task("blocked", TaskPriority.CRITICAL, null)
        val prerequisite = task("prerequisite", TaskPriority.LOW, null)
        val ranked = TaskPriorityEngine.rank(
            listOf(blocked, prerequisite),
            dependenciesByTask = mapOf(blocked.id to listOf(prerequisite.id))
        )

        assertEquals(prerequisite.id, ranked.first().task.id)
        assertTrue(ranked.last().reason.contains("Blocked by"))
    }

    @Test
    fun dailyPlanAvoidsBusyIntervalsAndReportsTasksThatDoNotFit() {
        val zone = ZoneId.of("UTC")
        val date = LocalDate.of(2027, 1, 15)
        val start = date.atTime(9, 0).atZone(zone).toInstant().toEpochMilli()
        val now = date.atTime(8, 0).atZone(zone).toInstant().toEpochMilli()
        val task = task("task", TaskPriority.HIGH, null, durationMinutes = 60)
        val plan = TaskScheduleEngine.planDay(
            tasks = listOf(task),
            date = date,
            zone = zone,
            busyIntervals = listOf(BusyInterval(start, start + 60 * 60 * 1000L, "Calendar event")),
            nowMillis = now
        )

        assertEquals(start + 60 * 60 * 1000L, plan.scheduled.single().startAtMillis)
        assertTrue(plan.conflicts.isEmpty())
    }

    @Test
    fun dailyPlanDetectsOverlappingScheduledTasksWithoutEstimatedDurations() {
        val zone = ZoneId.of("UTC")
        val date = LocalDate.of(2027, 1, 15)
        val start = date.atTime(10, 0).atZone(zone).toInstant().toEpochMilli()
        val first = task("first", TaskPriority.HIGH, null, durationMinutes = null)
            .copy(startAtMillis = start, status = TaskStatus.PLANNED)
        val second = task("second", TaskPriority.MEDIUM, null, durationMinutes = null)
            .copy(startAtMillis = start + 15 * 60 * 1000L, status = TaskStatus.PLANNED)

        val plan = TaskScheduleEngine.planDay(
            tasks = listOf(first, second),
            date = date,
            zone = zone,
            nowMillis = date.atStartOfDay(zone).toInstant().toEpochMilli()
        )

        assertTrue(plan.conflicts.any { it.task.id == first.id && it.overlappingLabel == second.title })
    }

    private fun task(
        id: String,
        priority: String,
        deadline: Long?,
        durationMinutes: Int? = 30
    ) = TaskEntity(
        id = id,
        ownerUid = "test-user",
        title = id,
        priority = priority,
        deadlineAtMillis = deadline,
        estimatedDurationMinutes = durationMinutes
    )
}
