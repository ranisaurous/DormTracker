package com.example.dormtracker.data.repository

import com.example.dormtracker.data.model.LogEntry
import com.example.dormtracker.data.model.Student
import com.google.firebase.firestore.FirebaseFirestore

object FirebaseRepository {

    private val db = FirebaseFirestore.getInstance()

    fun getStudent(adm: String, callback: (Student?, Exception?) -> Unit) {
        db.collection("students").document(adm).get()
            .addOnSuccessListener {
                callback(it.toObject(Student::class.java), null)
            }
            .addOnFailureListener {
                callback(null, it)
            }
    }

    fun addStudent(student: Student, onComplete: (Boolean, Exception?) -> Unit) {
        db.collection("students").document(student.admissionNumber).set(student)
            .addOnSuccessListener { onComplete(true, null) }
            .addOnFailureListener { onComplete(false, it) }
    }

    fun deleteStudent(adm: String, onComplete: (Boolean) -> Unit) {
        db.collection("students").document(adm).delete()
            .addOnCompleteListener { onComplete(it.isSuccessful) }
    }

    fun logAction(log: LogEntry, onComplete: (Boolean) -> Unit) {
        db.collection("logs").add(log)
            .addOnSuccessListener {
                val studentUpdates = mutableMapOf<String, Any>(
                    "status" to log.type
                )
                if (log.type == "IN") {
                    studentUpdates["lastCheckIn"] = log.timestamp
                } else {
                    studentUpdates["lastCheckOut"] = log.timestamp
                }

                db.collection("students").document(log.admissionNumber)
                    .update(studentUpdates)
                    .addOnCompleteListener { onComplete(it.isSuccessful) }
            }
            .addOnFailureListener { onComplete(false) }
    }

    fun getLogs(callback: (List<LogEntry>, Exception?) -> Unit) {
        db.collection("logs").get()
            .addOnSuccessListener {
                callback(it.toObjects(LogEntry::class.java), null)
            }
            .addOnFailureListener {
                callback(emptyList(), it)
            }
    }

    fun getAllStudents(callback: (List<Student>, Exception?) -> Unit) {
        db.collection("students").get()
            .addOnSuccessListener {
                callback(it.toObjects(Student::class.java), null)
            }
            .addOnFailureListener {
                callback(emptyList(), it)
            }
    }
}
