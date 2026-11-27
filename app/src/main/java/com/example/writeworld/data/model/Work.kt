package com.example.writeworld.data.model

data class Work(
    val id: String,
    val title: String,
    val author: String,
    val description: String,
    val genre: String,
    val type: WorkType,
    val format: WorkFormat,
    val chapters: List<Chapter> = emptyList()
)