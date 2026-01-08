package com.example.lessonschedule.data

data class Lesson(
    val name: String,
    val startTime: String,
    val endTime: String,
    val teacher: String,
    val room: String
)