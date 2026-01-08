package com.example.lessonschedule.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.lessonschedule.R
import com.example.lessonschedule.data.WeekItem
import com.example.lessonschedule.data.DayHeader
import com.example.lessonschedule.data.LessonItem
import com.example.lessonschedule.viewHolder.DayHeaderViewHolder
import com.example.lessonschedule.viewHolder.LessonViewHolder
import java.lang.IllegalStateException

class WeekAdapter(items: List<WeekItem>): RecyclerView.Adapter<RecyclerView.ViewHolder>() {

    private val weekItems = items

    override fun getItemViewType(position: Int): Int {
        return when(weekItems[position]){
            is DayHeader -> 0
            is LessonItem -> 1
            else -> 0
        }
    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): RecyclerView.ViewHolder {
        return when(viewType){
            0 -> {
                val view = LayoutInflater.from(parent.context)
                    .inflate(R.layout.day_item, parent, false)
                DayHeaderViewHolder(view)
            }
            1 -> {
                val view = LayoutInflater.from(parent.context)
                    .inflate(R.layout.lesson_list_item, parent, false)
                LessonViewHolder(view)
            }
            else -> throw IllegalStateException("Пустышка, все на доверии :)")
        }
    }

    override fun onBindViewHolder(
        holder: RecyclerView.ViewHolder,
        position: Int
    ) {
        when(val item = weekItems[position]){
            is DayHeader -> (holder as DayHeaderViewHolder).bind(item)
            is LessonItem -> (holder as LessonViewHolder).bind(item.lesson)
        }
    }

    override fun getItemCount(): Int {
        return weekItems.size
    }
}