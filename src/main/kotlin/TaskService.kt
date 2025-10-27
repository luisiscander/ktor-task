package com.example

import jdk.internal.org.jline.utils.ShutdownHooks

class TaskService(private val taskRepository: TaskRepository) {


    fun getAllTasks(): List<TaskModel> = taskRepository.getTasks()

    fun addTask(task: TaskModel): TaskModel ? {
        val foundTask = task.id?.let { getTaskById(it) }
        return if (foundTask == null) {
            taskRepository.addTask(task)
            task
        }else  null


    }

    fun getTaskById(id: String): TaskModel? = taskRepository.getTaskById(id)
    fun deleteTask(id: String) = taskRepository.deleteTask(id)
    fun updateTask(task: TaskModel, id: String): TaskModel? {

        return taskRepository.updateTask(task,id)

    }



}