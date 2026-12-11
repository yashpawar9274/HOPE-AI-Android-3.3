package com.jarvis.assistant.task

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Upsert
import kotlinx.coroutines.flow.Flow

@Dao
interface TaskDao {
    @Query(
        "SELECT * FROM hope_tasks WHERE ownerUid = :ownerUid " +
            "ORDER BY CASE WHEN deadlineAtMillis IS NULL THEN 1 ELSE 0 END, deadlineAtMillis, createdAtMillis DESC"
    )
    fun observeTasks(ownerUid: String): Flow<List<TaskEntity>>

    @Query("SELECT * FROM hope_tasks WHERE ownerUid = :ownerUid ORDER BY createdAtMillis DESC")
    suspend fun getTasks(ownerUid: String): List<TaskEntity>

    @Query("SELECT * FROM hope_tasks WHERE ownerUid = :ownerUid AND id = :taskId LIMIT 1")
    suspend fun getTask(ownerUid: String, taskId: String): TaskEntity?

    @Query("SELECT * FROM hope_tasks WHERE id = :taskId LIMIT 1")
    suspend fun getTaskById(taskId: String): TaskEntity?

    @Query(
        "SELECT * FROM hope_tasks WHERE ownerUid = :ownerUid " +
            "AND (title LIKE '%' || :query || '%' OR description LIKE '%' || :query || '%' OR notes LIKE '%' || :query || '%') " +
            "ORDER BY CASE WHEN deadlineAtMillis IS NULL THEN 1 ELSE 0 END, deadlineAtMillis, createdAtMillis DESC"
    )
    suspend fun search(ownerUid: String, query: String): List<TaskEntity>

    @Query("SELECT * FROM hope_tasks WHERE ownerUid = :ownerUid AND parentTaskId = :parentTaskId")
    suspend fun getSubtasks(ownerUid: String, parentTaskId: String): List<TaskEntity>

    @Upsert
    suspend fun upsert(task: TaskEntity)

    @Query("DELETE FROM hope_tasks WHERE ownerUid = :ownerUid AND id = :taskId")
    suspend fun delete(ownerUid: String, taskId: String): Int

    @Query(
        "SELECT dependsOnTaskId FROM hope_task_dependencies " +
            "WHERE ownerUid = :ownerUid AND taskId = :taskId"
    )
    suspend fun getDependencies(ownerUid: String, taskId: String): List<String>

    @Query(
        "SELECT taskId FROM hope_task_dependencies " +
            "WHERE ownerUid = :ownerUid AND dependsOnTaskId = :taskId"
    )
    suspend fun getDependents(ownerUid: String, taskId: String): List<String>

    @Query("DELETE FROM hope_task_dependencies WHERE ownerUid = :ownerUid AND taskId = :taskId")
    suspend fun deleteDependencies(ownerUid: String, taskId: String)

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertDependencies(dependencies: List<TaskDependencyEntity>)
}
