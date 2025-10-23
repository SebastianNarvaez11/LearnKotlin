package com.sebastiannarvaez.learnjetpackcompose.TodoApp

data class Task(
    val id: String = java.util.UUID.randomUUID().toString(),
    val title: String,
    val isReady: Boolean
)
