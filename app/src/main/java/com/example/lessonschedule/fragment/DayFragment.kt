package com.example.lessonschedule.fragment

import android.os.Bundle
import android.view.View
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.lessonschedule.R
import com.example.lessonschedule.adapter.TodayLessonsAdapter
import com.example.lessonschedule.data.Lesson

class DayFragment(
    private val data: List<Lesson>
): Fragment(R.layout.fragment_day) {
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val recyclerView = view.findViewById<RecyclerView>(R.id.day_recycler_view)
        recyclerView.layoutManager = LinearLayoutManager(context)
        recyclerView.adapter = TodayLessonsAdapter(data)
    }
}