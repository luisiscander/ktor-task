package com.example

import kotlinx.serialization.Serializable
import java.util.UUID
import kotlin.uuid.ExperimentalUuidApi
import kotlin.uuid.Uuid


enum class Priority{
    HIGH, MEDIUM, LOW

}
@Serializable
data class TaskModel @OptIn(ExperimentalUuidApi::class) constructor(
    val id: String? = Uuid.random().toString(),
    val name:String,
    val description:String,
    val priority:Priority

)
