package com.example.lessonschedule.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.lessonschedule.R
import com.example.lessonschedule.data.Lesson
import com.example.lessonschedule.viewHolder.LessonViewHolder

class TodayLessonsAdapter(
    private val lessons: List<Lesson>
): RecyclerView.Adapter<LessonViewHolder>() {
    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): LessonViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.lesson_list_item, parent, false)

        return LessonViewHolder(view)
    }

    override fun onBindViewHolder(
        holder: LessonViewHolder,
        position: Int
    ) {
        holder.bind(lessons[position])
    }

    override fun getItemCount(): Int {
        return lessons.size
    }
}