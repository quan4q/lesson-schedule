package com.example.lessonschedule.viewHolder

import android.view.View
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.lessonschedule.R
import com.example.lessonschedule.data.Lesson

class LessonViewHolder(itemView: View): RecyclerView.ViewHolder(itemView) {
    private val lessonName: TextView = itemView.findViewById(R.id.lesson_name)
    private val startTime: TextView = itemView.findViewById(R.id.start_time)
    private val endTime: TextView = itemView.findViewById(R.id.end_time)
    private val room: TextView = itemView.findViewById(R.id.room)
    private val teacher: TextView = itemView.findViewById(R.id.teacher)


    fun bind(lesson: Lesson){
        lessonName.text = lesson.name
        startTime.text = lesson.startTime
        endTime.text = lesson.endTime
        room.text = lesson.room
        teacher.text = lesson.teacher
    }
}