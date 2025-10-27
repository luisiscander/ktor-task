package com.example




class TaskRepository {

    private val tasks= mutableListOf<TaskModel>()


    fun addTask(taskModel: TaskModel) = tasks.add(taskModel)
    fun getTasks():List<TaskModel> =  tasks
    fun getTaskById(id: String?):TaskModel? = tasks.find { it.id == id }
    fun deleteTask(id: String):TaskModel?{

        val task = tasks.find { it.id == id }
       val deleted= tasks.remove(task)
        return if(deleted) task else null

    }


    fun updateTask(taskRequest: TaskModel, id: String): TaskModel? {

        val index = tasks.indexOfFirst { it.id == id }
        if (index != -1) {
            val updatedTask = taskRequest.copy(id = id)
            tasks[index] = updatedTask
            return updatedTask
        }
        return null

    }




}