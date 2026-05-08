package com.example.dormtracker.data.model

data class LogEntry(
    val admissionNumber: String = "",
    val name: String = "",
    val dorm: String = "",
    val type: String = "",
    val timestamp: Long = System.currentTimeMillis()
)