package com.example.lessonschedule.data

import com.example.lessonschedule.data.Lesson

data class DayOfWeek(
    val name: String,
    val lessons: List<Lesson>
)