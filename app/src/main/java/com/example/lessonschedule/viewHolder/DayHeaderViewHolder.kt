package com.example.lessonschedule.viewHolder

import android.view.View
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.lessonschedule.R
import com.example.lessonschedule.data.DayHeader

class DayHeaderViewHolder(itemView: View): RecyclerView.ViewHolder(itemView) {
    fun bind(header: DayHeader){
        val dayName: TextView = itemView.findViewById(R.id.day_name)
        dayName.text = header.dayName
    }
}