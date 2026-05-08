package com.example.dormtracker.data.model

data class Student(
    val admissionNumber: String = "",
    val name: String = "",
    val dorm: String = "",
    val status: String = "OUT",
    val lastCheckIn: Long = 0,
    val lastCheckOut: Long = 0
)