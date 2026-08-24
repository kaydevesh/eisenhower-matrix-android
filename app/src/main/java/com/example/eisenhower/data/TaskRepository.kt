package com.example.eisenhower.data

import kotlinx.coroutines.flow.Flow

class TaskRepository(private val dao: TaskDao) {

    fun observeAll(): Flow<List<Task>> = dao.observeAll()

    suspend fun getById(id: Long): Task? = dao.getById(id)

    suspend fun addTask(title: String, notes: String, quadrant: Quadrant): Long {
        return dao.insert(Task(title = title, notes = notes, quadrant = quadrant))
    }

    suspend fun insertTask(task: Task): Long = dao.insert(task)

    suspend fun updateTask(task: Task) = dao.update(task)

    suspend fun toggleDone(task: Task) {
        dao.update(task.copy(isDone = !task.isDone))
    }

    suspend fun deleteTask(task: Task) = dao.delete(task)

    suspend fun clearQuadrant(quadrant: Quadrant) = dao.clearQuadrant(quadrant)

    suspend fun clearCompleted() = dao.clearCompleted()
}