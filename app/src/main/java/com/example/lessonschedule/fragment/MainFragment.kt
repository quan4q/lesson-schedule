package com.example.lessonschedule.fragment

import android.icu.util.Calendar
import android.os.Bundle
import android.view.View
import androidx.core.view.isVisible
import androidx.fragment.app.Fragment
import com.example.lessonschedule.R
import com.example.lessonschedule.data.DayHeader
import com.example.lessonschedule.data.Lesson
import com.example.lessonschedule.data.LessonItem
import com.example.lessonschedule.data.WeekItem
import com.example.lessonschedule.databinding.FragmentMainBinding
import com.google.android.material.bottomnavigation.BottomNavigationView
import dev.androidbroadcast.vbpd.viewBinding

class MainFragment: Fragment(R.layout.fragment_main) {

    private val binding: FragmentMainBinding by viewBinding(FragmentMainBinding::bind)

    private var isEven = true

    private val evenWeekDays = listOf(
        "Monday" to listOf(
            Lesson("Math", "09:00", "10:30", "Petrov P.P.", "201"),
            Lesson("Physics", "11:00", "12:30", "Sidorov S.S.", "305"),
            Lesson("Physical Education", "14:00", "15:30", "Borisov B.B.", "Gym")
        ),
        "Tuesday" to listOf(
            Lesson("Chemistry", "10:00", "11:30", "Kozlov K.K.", "250"),
            Lesson("Biology", "13:00", "14:30", "Ivanova I.I.", "132a"),
            Lesson("English", "15:00", "16:30", "Novikova N.N.", "120")
        ),
        "Wednesday" to listOf(
            Lesson("History", "09:30", "11:00", "Smirnov S.S.", "100"),
            Lesson("Literature", "11:30", "13:00", "Volkova V.V.", "205"),
            Lesson("Art", "14:30", "16:00", "Mikhaylov M.M.", "Art Room")
        ),
        "Thursday" to listOf(
            Lesson("Geography", "10:00", "11:30", "Antonov A.A.", "210"),
            Lesson("Computer Science", "12:00", "13:30", "Zhukov Z.Z.", "Lab 3"),
            Lesson("Music", "14:30", "16:00", "Fedorova F.F.", "Auditorium")
        ),
        "Friday" to listOf(
            Lesson("Algebra", "09:00", "10:30", "Petrov P.P.", "201"),
            Lesson("Geometry", "11:00", "12:30", "Petrov P.P.", "201"),
            Lesson("Social Studies", "13:30", "15:00", "Kuznetsov K.K.", "105"),
            Lesson("Laboratory Practice", "15:30", "17:00", "Sokolova S.S.", "Lab 2")
        ),
        "Saturday" to listOf(
            Lesson("Elective Physics", "10:00", "11:30", "Sidorov S.S.", "305"),
            Lesson("Creative Writing", "12:00", "13:30", "Volkova V.V.", "205")
        ),
        "Sunday" to listOf(
            Lesson("Self-Study", "10:00", "12:00", "", "Library"),
            Lesson("Club Meeting", "14:00", "16:00", "All Teachers", "Conference Hall")
        )
    )

    private val oddWeekDays = listOf(
        "Monday" to listOf(
            Lesson("Literature", "09:30", "11:00", "Volkova V.V.", "205"),
            Lesson("Biology", "11:30", "13:00", "Ivanova I.I.", "132a"),
            Lesson("Physical Education", "14:30", "16:00", "Borisov B.B.", "Gym")
        ),
        "Tuesday" to listOf(
            Lesson("Algebra", "09:00", "10:30", "Petrov P.P.", "201"),
            Lesson("Chemistry", "11:00", "12:30", "Kozlov K.K.", "250"),
            Lesson("Art", "14:00", "15:30", "Mikhaylov M.M.", "Art Room")
        ),
        "Wednesday" to listOf(
            Lesson("Geography", "10:00", "11:30", "Antonov A.A.", "210"),
            Lesson("English", "12:00", "13:30", "Novikova N.N.", "120"),
            Lesson("Laboratory Practice", "14:30", "16:00", "Sokolova S.S.", "Lab 2")
        ),
        "Thursday" to listOf(
            Lesson("Physics", "09:00", "10:30", "Sidorov S.S.", "305"),
            Lesson("Computer Science", "11:00", "12:30", "Zhukov Z.Z.", "Lab 3"),
            Lesson("Music", "14:00", "15:30", "Fedorova F.F.", "Auditorium")
        ),
        "Friday" to listOf(
            Lesson("History", "09:30", "11:00", "Smirnov S.S.", "100"),
            Lesson("Social Studies", "11:30", "13:00", "Kuznetsov K.K.", "105"),
            Lesson("Elective Physics", "14:30", "16:00", "Sidorov S.S.", "305")
        ),
        "Saturday" to listOf(
            Lesson("Creative Writing", "10:30", "12:00", "Volkova V.V.", "205"),
            Lesson("Self-Study", "13:00", "15:00", "", "Library")
        ),
        "Sunday" to listOf(
            Lesson("Club Meeting", "11:00", "13:00", "All Teachers", "Conference Hall"),
            Lesson("Free Period", "14:00", "16:00", "", "Common Room")
        )
    )
    private val daysOfWeek = listOf(
        "Sunday",
        "Monday",
        "Tuesday",
        "Wednesday",
        "Thursday",
        "Friday",
        "Sunday"
    )

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val bottomNav = view.findViewById<BottomNavigationView>(R.id.bottom_nav)
        val layoutId = R.id.child_fragment_layout

        childFragmentManager.beginTransaction()
            .replace(layoutId, WeekFragment(createDataForWeek()))
            .commit()

        binding.changeWeekToolbar.setOnMenuItemClickListener { item ->
            if(item.itemId == R.id.change_week){
                isEven = !isEven
                binding.changeWeekToolbar.title = if (isEven) "Четная неделя" else "Нечетная неделя"
                updateWeekLessons(layoutId)
                true
            }
            else{
                false
            }
        }

        bottomNav.setOnItemSelectedListener { item ->
            binding.changeWeekToolbar.isVisible = item.itemId == R.id.week

            val fragment = when (item.itemId) {
                R.id.week -> WeekFragment(createDataForWeek())
                R.id.day -> DayFragment(createDataForDay())
                else -> WeekFragment(createDataForWeek())
            }

            childFragmentManager.beginTransaction()
                .replace(layoutId, fragment)
                .commit()

            true
        }
    }

    private fun updateWeekLessons(layoutId: Int){
        val fragment = WeekFragment(createDataForWeek())

        childFragmentManager.beginTransaction()
            .replace(layoutId, fragment)
            .commit()
    }

    private fun createDataForWeek(): List<WeekItem> {
        val result = mutableListOf<WeekItem>()

        val weekDays = if (isEven) evenWeekDays else oddWeekDays

        for ((dayName, lessons) in weekDays) {
            result.add(DayHeader(dayName))
            for (lesson in lessons) {
                result.add(LessonItem(lesson))
            }
        }
        return result
    }

    private fun createDataForDay(): List<Lesson> {
        val result = mutableListOf<Lesson>()
        val dateNow = Calendar.getInstance()
        val dayNow = dateNow.get(Calendar.DAY_OF_WEEK)
        val dayOfWeek = daysOfWeek[dayNow - 1]

        for ((dayName, lessons) in evenWeekDays) {
            if(dayName == dayOfWeek){
                for(lesson in lessons){
                    result.add(lesson)
                }
            }
        }
        return result
    }
}