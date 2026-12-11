package com.jarvis.assistant.ui.settings

import android.app.DatePickerDialog
import android.app.TimePickerDialog
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.Spinner
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.setPadding
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import com.google.android.material.card.MaterialCardView
import com.google.android.material.dialog.MaterialAlertDialogBuilder
import com.jarvis.assistant.R
import com.jarvis.assistant.calendar.CalendarManager
import com.jarvis.assistant.databinding.ActivityTaskPlannerBinding
import com.jarvis.assistant.license.LicenseManager
import com.jarvis.assistant.task.BusyInterval
import com.jarvis.assistant.task.TaskEntity
import com.jarvis.assistant.task.TaskPriority
import com.jarvis.assistant.task.TaskPriorityEngine
import com.jarvis.assistant.task.TaskRepository
import com.jarvis.assistant.task.TaskScheduleEngine
import com.jarvis.assistant.task.TaskStatus
import com.jarvis.assistant.util.ThemeManager
import java.time.Instant
import java.time.LocalDate
import java.time.ZoneId
import java.time.format.DateTimeFormatter
import java.util.Locale
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch

class TaskPlannerActivity : AppCompatActivity() {
    private lateinit var binding: ActivityTaskPlannerBinding
    private lateinit var repository: TaskRepository
    private val calendarManager by lazy { CalendarManager(this) }
    private var selectedStatus: String? = null
    private var searchQuery = ""
    private var latestTasks: List<TaskEntity> = emptyList()

    override fun onCreate(savedInstanceState: Bundle?) {
        ThemeManager.applyTheme(this)
        super.onCreate(savedInstanceState)
        binding = ActivityTaskPlannerBinding.inflate(layoutInflater)
        setContentView(binding.root)
        ThemeManager.applyDynamicBackground(binding.root)

        val ownerUid = LicenseManager.currentUser(this)?.uid
        if (ownerUid.isNullOrBlank()) {
            Toast.makeText(this, "Sign in to manage your tasks.", Toast.LENGTH_LONG).show()
            finish()
            return
        }
        repository = TaskRepository(this, ownerUid)
        binding.tvPlannerDate.text = LocalDate.now().format(DateTimeFormatter.ofPattern("EEEE, MMMM d", Locale.getDefault())) +
            " · " + java.time.LocalTime.now().format(DateTimeFormatter.ofPattern("h:mm a", Locale.getDefault()))
        binding.btnAddTask.setOnClickListener { showTaskEditor() }
        binding.btnPlanDay.setOnClickListener { showDailyPlan() }
        binding.taskFilters.addOnButtonCheckedListener { _, checkedId, isChecked ->
            if (isChecked) {
                selectedStatus = when (checkedId) {
                    R.id.filterInbox -> TaskStatus.INBOX
                    R.id.filterPlanned -> TaskStatus.PLANNED
                    R.id.filterCompleted -> TaskStatus.COMPLETED
                    R.id.filterOverdue -> OVERDUE_FILTER
                    else -> null
                }
                renderTasks()
            }
        }
        binding.taskSearch.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) = Unit
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                searchQuery = s?.toString().orEmpty().trim()
                renderTasks()
            }
            override fun afterTextChanged(s: Editable?) = Unit
        })
        lifecycleScope.launch {
            repeatOnLifecycle(Lifecycle.State.STARTED) {
                repository.observeTasks().collectLatest { tasks ->
                    latestTasks = tasks
                    renderTasks()
                }
            }
        }
    }

    private fun renderTasks() {
        if (!::repository.isInitialized || !::binding.isInitialized) return
        lifecycleScope.launch {
            val all = repository.list(query = searchQuery)
            val ranked = repository.rankedTasks()
            val now = System.currentTimeMillis()
            val visible = all.filter { task ->
                when (selectedStatus) {
                    null -> true
                    OVERDUE_FILTER -> task.status !in setOf(TaskStatus.COMPLETED, TaskStatus.CANCELLED) &&
                        task.deadlineAtMillis?.let { it < now } == true
                    else -> task.status == selectedStatus
                }
            }
            val completed = latestTasks.count { it.status == TaskStatus.COMPLETED }
            val overdue = latestTasks.count {
                it.status !in setOf(TaskStatus.COMPLETED, TaskStatus.CANCELLED) &&
                    it.deadlineAtMillis?.let { deadline -> deadline < now } == true
            }
            val active = latestTasks.count { it.status !in setOf(TaskStatus.COMPLETED, TaskStatus.CANCELLED) }
            val progress = if (latestTasks.isEmpty()) 0 else
                latestTasks.sumOf(TaskEntity::progressPercent) / latestTasks.size
            val priorities = latestTasks.filter { it.status !in setOf(TaskStatus.COMPLETED, TaskStatus.CANCELLED) }
                .groupingBy(TaskEntity::priority).eachCount()
            binding.tvPlannerSummary.text =
                "$active active · $completed completed · $overdue overdue\n" +
                    "Average progress: $progress% · Critical ${priorities[TaskPriority.CRITICAL] ?: 0} · " +
                    "High ${priorities[TaskPriority.HIGH] ?: 0} · " +
                    "Medium ${priorities[TaskPriority.MEDIUM] ?: 0} · Low ${priorities[TaskPriority.LOW] ?: 0}"
            val upcoming = latestTasks
                .filter {
                    it.status !in setOf(TaskStatus.COMPLETED, TaskStatus.CANCELLED) &&
                        it.startAtMillis?.let { start -> start >= now } == true
                }
                .minByOrNull { it.startAtMillis ?: Long.MAX_VALUE }
            val next = ranked.firstOrNull { it.score >= 0 }
            binding.tvNextTask.text = when {
                upcoming != null -> "Next scheduled: ${upcoming.title} · ${formatTime(upcoming.startAtMillis!!)}"
                next != null -> "Recommended next: ${next.task.title}. ${next.reason}"
                else -> "No unblocked task is ready. Add a task or complete its dependencies."
            }
            renderTimeline(now)
            binding.taskList.removeAllViews()
            binding.tvTaskEmpty.visibility = if (visible.isEmpty()) View.VISIBLE else View.GONE
            visible.forEach { task -> binding.taskList.addView(taskCard(task)) }
        }
    }

    private fun renderTimeline(nowMillis: Long) {
        binding.timelineList.removeAllViews()
        val zone = ZoneId.systemDefault()
        val todayStart = LocalDate.now(zone).atStartOfDay(zone).toInstant().toEpochMilli()
        val tomorrowStart = LocalDate.now(zone).plusDays(1).atStartOfDay(zone).toInstant().toEpochMilli()
        val scheduledToday = latestTasks
            .filter {
                it.status !in setOf(TaskStatus.COMPLETED, TaskStatus.CANCELLED) &&
                    it.startAtMillis?.let { start -> start in todayStart until tomorrowStart } == true
            }
            .sortedBy { it.startAtMillis }
        val rows = if (scheduledToday.isEmpty()) {
            listOf(if (nowMillis >= tomorrowStart) "No tasks scheduled for today." else "No tasks scheduled yet.")
        } else scheduledToday.map { task ->
            "${formatTime(task.startAtMillis!!)} · ${task.title} · ${task.priority.lowercase()}"
        }
        rows.forEach { row ->
            binding.timelineList.addView(TextView(this).apply {
                text = row
                textSize = 14f
                setTextColor(resolveThemeColor(R.attr.themeTextPrimary, R.color.text_primary))
                setPadding(dp(12), dp(8), dp(12), dp(8))
            })
        }
    }

    private fun taskCard(task: TaskEntity): View {
        val card = MaterialCardView(this).apply {
            radius = dp(16).toFloat()
            cardElevation = dp(1).toFloat()
            setCardBackgroundColor(resolveThemeColor(R.attr.themeCardBg, R.color.bg_card))
            strokeWidth = dp(1)
            setStrokeColor(resolveThemeColor(R.attr.themeCardBorder, R.color.border_subtle))
            layoutParams = LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.WRAP_CONTENT
            ).apply { bottomMargin = dp(10) }
            isClickable = true
            isFocusable = true
        }
        val content = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp(16))
        }
        val heading = TextView(this).apply {
            text = "${task.title}  ·  ${task.priority.lowercase().replaceFirstChar(Char::uppercase)}"
            textSize = 16f
            setTextColor(resolveThemeColor(R.attr.themeTextPrimary, R.color.text_primary))
        }
        val status = TextView(this).apply {
            val deadline = task.deadlineAtMillis?.let { formatTime(it) } ?: "No deadline"
            text = "${task.status.replace('_', ' ').lowercase().replaceFirstChar(Char::uppercase)} · " +
                "${task.progressPercent}% · $deadline"
            textSize = 13f
            setTextColor(resolveThemeColor(R.attr.themeTextMuted, R.color.text_muted))
        }
        content.addView(heading)
        content.addView(status, LinearLayout.LayoutParams(
            ViewGroup.LayoutParams.MATCH_PARENT,
            ViewGroup.LayoutParams.WRAP_CONTENT
        ).apply { topMargin = dp(4) })
        task.description.takeIf(String::isNotBlank)?.let { description ->
            content.addView(TextView(this).apply {
                text = description
                textSize = 14f
                setTextColor(resolveThemeColor(R.attr.themeTextMuted, R.color.text_muted))
                maxLines = 3
            }, LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.WRAP_CONTENT
            ).apply { topMargin = dp(6) })
        }
        card.addView(content)
        card.setOnClickListener { showTaskActions(task) }
        return card
    }

    private fun showTaskEditor(parentTaskId: String? = null) {
        val title = EditText(this).apply {
            hint = "Task title"
            setSingleLine(true)
        }
        val description = EditText(this).apply {
            hint = "Description (optional)"
            minLines = 2
        }
        val category = EditText(this).apply {
            hint = "Category (optional)"
            setSingleLine(true)
        }
        val estimate = EditText(this).apply {
            hint = "Estimated minutes (optional)"
            inputType = android.text.InputType.TYPE_CLASS_NUMBER
            setSingleLine(true)
        }
        val priority = Spinner(this).apply {
            adapter = ArrayAdapter(
                this@TaskPlannerActivity,
                android.R.layout.simple_spinner_dropdown_item,
                listOf(TaskPriority.CRITICAL, TaskPriority.HIGH, TaskPriority.MEDIUM, TaskPriority.LOW)
            )
            setSelection(2)
        }
        val recurrence = Spinner(this).apply {
            adapter = ArrayAdapter(
                this@TaskPlannerActivity,
                android.R.layout.simple_spinner_dropdown_item,
                listOf("NONE", "DAILY", "WEEKLY", "MONTHLY")
            )
        }
        var deadlineAt: Long? = null
        var reminderAt: Long? = null
        val deadlineButton = com.google.android.material.button.MaterialButton(this).apply {
            text = "Set deadline and reminder"
            setOnClickListener { chooseDeadline { selected ->
                deadlineAt = selected
                reminderAt = selected
                text = "Deadline: ${formatTime(selected)}"
            } }
        }
        val form = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp(20), dp(8), dp(20), 0)
            addView(title)
            addView(description)
            addView(category)
            addView(estimate)
            addView(priority)
            addView(recurrence)
            addView(deadlineButton)
        }
        MaterialAlertDialogBuilder(this)
            .setTitle(if (parentTaskId == null) "New task" else "New subtask")
            .setView(form)
            .setPositiveButton("Save") { _, _ ->
                val cleanTitle = title.text?.toString()?.trim().orEmpty()
                if (cleanTitle.isBlank()) {
                    Toast.makeText(this, "Enter a task title.", Toast.LENGTH_LONG).show()
                    return@setPositiveButton
                }
                lifecycleScope.launch {
                    try {
                        repository.create(
                            title = cleanTitle,
                            description = description.text?.toString().orEmpty(),
                            category = category.text?.toString().orEmpty().ifBlank { "General" },
                            priority = priority.selectedItem.toString(),
                            deadlineAtMillis = deadlineAt,
                            estimatedDurationMinutes = estimate.text?.toString()?.toIntOrNull(),
                            recurrence = recurrence.selectedItem.toString(),
                            reminderAtMillis = reminderAt,
                            parentTaskId = parentTaskId
                        )
                        Toast.makeText(this@TaskPlannerActivity, "Task saved.", Toast.LENGTH_SHORT).show()
                    } catch (error: Exception) {
                        showError("Could not save task", error)
                    }
                }
            }
            .setNegativeButton("Cancel", null)
            .show()
    }

    private fun showTaskActions(task: TaskEntity) {
        val actions = listOf("Start task", "Update progress", "Complete task", "Add subtask", "Edit details", "Delete task")
        MaterialAlertDialogBuilder(this)
            .setTitle(task.title)
            .setItems(actions.toTypedArray()) { _, which ->
                when (which) {
                    0 -> changeStatus(task, TaskStatus.IN_PROGRESS)
                    1 -> chooseProgress(task)
                    2 -> changeStatus(task, TaskStatus.COMPLETED)
                    3 -> showTaskEditor(task.id)
                    4 -> editTask(task)
                    5 -> confirmDelete(task)
                }
            }
            .setNegativeButton("Close", null)
            .show()
    }

    private fun editTask(task: TaskEntity) {
        val title = EditText(this).apply { setText(task.title); setSingleLine(true) }
        val description = EditText(this).apply { setText(task.description); minLines = 2 }
        val content = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp(20), dp(8), dp(20), 0)
            addView(title)
            addView(description)
        }
        MaterialAlertDialogBuilder(this)
            .setTitle("Edit task")
            .setView(content)
            .setPositiveButton("Save") { _, _ ->
                lifecycleScope.launch {
                    try {
                        repository.save(task.copy(
                            title = title.text?.toString().orEmpty(),
                            description = description.text?.toString().orEmpty()
                        ))
                    } catch (error: Exception) {
                        showError("Could not update task", error)
                    }
                }
            }
            .setNegativeButton("Cancel", null)
            .show()
    }

    private fun chooseProgress(task: TaskEntity) {
        val options = arrayOf("0%", "25%", "50%", "75%", "100%")
        val initial = (task.progressPercent / 25).coerceIn(0, 4)
        MaterialAlertDialogBuilder(this)
            .setTitle("Task progress")
            .setSingleChoiceItems(options, initial, null)
            .setPositiveButton("Save") { dialog, _ ->
                val selected = (dialog as? androidx.appcompat.app.AlertDialog)?.listView?.checkedItemPosition ?: initial
                lifecycleScope.launch {
                    try {
                        repository.updateProgress(task.id, selected * 25)
                    } catch (error: Exception) {
                        showError("Could not update progress", error)
                    }
                }
            }
            .setNegativeButton("Cancel", null)
            .show()
    }

    private fun changeStatus(task: TaskEntity, status: String) {
        lifecycleScope.launch {
            try {
                repository.setStatus(task.id, status)
            } catch (error: Exception) {
                showError("Could not update task", error)
            }
        }
    }

    private fun confirmDelete(task: TaskEntity) {
        MaterialAlertDialogBuilder(this)
            .setTitle("Delete task?")
            .setMessage("Delete “${task.title}”? This cannot be undone.")
            .setPositiveButton("Delete") { _, _ ->
                lifecycleScope.launch {
                    try {
                        repository.delete(task.id)
                    } catch (error: Exception) {
                        showError("Could not delete task", error)
                    }
                }
            }
            .setNegativeButton("Cancel", null)
            .show()
    }

    private fun showDailyPlan() {
        lifecycleScope.launch {
            try {
                val date = LocalDate.now()
                val zone = ZoneId.systemDefault()
                val dayStart = date.atStartOfDay(zone).toInstant().toEpochMilli()
                val dayEnd = date.plusDays(1).atStartOfDay(zone).toInstant().toEpochMilli()
                val busy = if (calendarManager.hasReadPermission()) {
                    calendarManager.events(dayStart, dayEnd).map {
                        BusyInterval(it.startAtMillis, it.endAtMillis, it.title.ifBlank { "Calendar event" })
                    }
                } else emptyList()
                val plan = repository.planDay(date, zone, busy)
                val message = buildString {
                    if (plan.scheduled.isNotEmpty()) {
                        appendLine("Suggested timeline:")
                        plan.scheduled.forEach { slot ->
                            appendLine("${formatTime(slot.startAtMillis)}–${formatTime(slot.endAtMillis)}  ${slot.task.title}")
                        }
                    } else {
                        appendLine("No additional tasks fit into today's 9 AM–6 PM planning window.")
                    }
                    if (plan.conflicts.isNotEmpty()) {
                        appendLine()
                        appendLine("Conflicts:")
                        plan.conflicts.forEach { appendLine("${it.task.title} overlaps ${it.overlappingLabel}.") }
                    }
                    if (plan.unscheduled.isNotEmpty()) {
                        appendLine()
                        appendLine("Not scheduled: ${plan.unscheduled.joinToString { it.title }}")
                    }
                    if (!calendarManager.hasReadPermission()) {
                        appendLine()
                        append("Calendar wasn't checked because calendar access is not granted.")
                    }
                }
                MaterialAlertDialogBuilder(this@TaskPlannerActivity)
                    .setTitle("Today's suggested plan")
                    .setMessage(message.trim())
                    .setPositiveButton(if (plan.scheduled.isEmpty()) "Close" else "Apply plan") { _, _ ->
                        if (plan.scheduled.isNotEmpty()) {
                            lifecycleScope.launch {
                                try {
                                    repository.applyPlan(plan)
                                    Toast.makeText(this@TaskPlannerActivity, "Plan saved.", Toast.LENGTH_SHORT).show()
                                } catch (error: Exception) {
                                    showError("Could not save plan", error)
                                }
                            }
                        }
                    }
                    .setNegativeButton(if (plan.scheduled.isEmpty()) null else "Cancel", null)
                    .show()
            } catch (error: Exception) {
                showError("Could not create today's plan", error)
            }
        }
    }

    private fun chooseDeadline(onSelected: (Long) -> Unit) {
        val today = LocalDate.now()
        DatePickerDialog(this, { _, year, month, day ->
            TimePickerDialog(this, { _, hour, minute ->
                val selected = LocalDate.of(year, month + 1, day).atTime(hour, minute)
                    .atZone(ZoneId.systemDefault()).toInstant().toEpochMilli()
                if (selected <= System.currentTimeMillis()) {
                    Toast.makeText(this, "Choose a future deadline.", Toast.LENGTH_LONG).show()
                } else onSelected(selected)
            }, 17, 0, false).show()
        }, today.year, today.monthValue - 1, today.dayOfMonth).show()
    }

    private fun showError(prefix: String, error: Exception) {
        Toast.makeText(this, "$prefix: ${error.message ?: "unexpected error"}", Toast.LENGTH_LONG).show()
    }

    private fun resolveThemeColor(attribute: Int, fallback: Int): Int {
        val value = android.util.TypedValue()
        return if (theme.resolveAttribute(attribute, value, true) && value.resourceId != 0) {
            androidx.core.content.ContextCompat.getColor(this, value.resourceId)
        } else if (value.type in android.util.TypedValue.TYPE_FIRST_COLOR_INT..android.util.TypedValue.TYPE_LAST_COLOR_INT) {
            value.data
        } else {
            androidx.core.content.ContextCompat.getColor(this, fallback)
        }
    }

    private fun formatTime(millis: Long): String =
        Instant.ofEpochMilli(millis).atZone(ZoneId.systemDefault())
            .format(DateTimeFormatter.ofPattern("EEE, MMM d · h:mm a", Locale.getDefault()))

    private fun dp(value: Int): Int = (value * resources.displayMetrics.density).toInt()

    private companion object {
        const val OVERDUE_FILTER = "OVERDUE_DEADLINE"
    }
}
