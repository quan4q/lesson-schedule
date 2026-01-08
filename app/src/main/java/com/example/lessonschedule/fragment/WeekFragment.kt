package com.example.lessonschedule.fragment

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.lessonschedule.R
import com.example.lessonschedule.data.WeekItem
import com.example.lessonschedule.adapter.WeekAdapter
import com.example.lessonschedule.data.DayHeader
import com.example.lessonschedule.data.Lesson
import com.example.lessonschedule.data.LessonItem
import com.example.lessonschedule.databinding.FragmentWeekBinding
import dev.androidbroadcast.vbpd.viewBinding

class WeekFragment (
    private val data: List<WeekItem>
): Fragment(R.layout.lessons_list) {

    private lateinit var recyclerView: RecyclerView

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        recyclerView = view.findViewById(R.id.lesson_recycler_view)
        recyclerView.layoutManager = LinearLayoutManager(requireContext())

        val weekAdapter = WeekAdapter(data)

        recyclerView.adapter = weekAdapter
    }
}