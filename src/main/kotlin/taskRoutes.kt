package com.example

import io.ktor.http.ContentType
import io.ktor.http.HttpHeaders
import io.ktor.http.HttpStatusCode
import io.ktor.server.request.receive
import io.ktor.server.response.header
import io.ktor.server.response.respond
import io.ktor.server.response.respondText
import io.ktor.server.routing.Routing
import io.ktor.server.routing.get
import io.ktor.server.routing.post
import io.ktor.server.routing.put
import kotlin.uuid.ExperimentalUuidApi
import kotlin.uuid.Uuid


@OptIn(ExperimentalUuidApi::class)
fun Routing.taskRoutes(taskService: TaskService) {


    post("/task") {

        val task = call.receive<TaskModel>()
       val createdTask = taskService.addTask(task.copy(id = Uuid.random().toString()))?: return@post call.respond(HttpStatusCode.BadRequest)
        call.response.header("id", value = createdTask.id.toString())
        call.respond(HttpStatusCode.Created,createdTask)

    }


    get("/task") {
        val task = taskService.getAllTasks()

     call.respond(HttpStatusCode.OK, task)

    }

    get("/task/{id}"){

        val id = call.parameters["id"]?.trim()

        if( id != null){
           val currentTask = taskService.getTaskById(id)
            if (currentTask != null){
                call.respond(HttpStatusCode.OK,currentTask)
            }else call.respond(HttpStatusCode.NotFound)


        }else call.respond(HttpStatusCode.NotFound)
    }


    put("/task/{id}"){

        val id = call.parameters["id"]?.trim()?: return@put call.respond(HttpStatusCode.BadRequest)

       // val updatedTask = call.receive<TaskModel>()
        val createdTask= taskService.updateTask(call.receive(),id)
        if ( createdTask != null ){
            call.respond(HttpStatusCode.OK,createdTask)
        }else call.respond(HttpStatusCode.NotFound)




    }







}