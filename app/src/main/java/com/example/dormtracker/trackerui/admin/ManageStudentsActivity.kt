package com.example.dormtracker.trackerui.admin

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.core.widget.addTextChangedListener
import androidx.recyclerview.widget.LinearLayoutManager
import android.view.View
import androidx.appcompat.app.AlertDialog
import com.example.dormtracker.R
import com.example.dormtracker.data.model.Student
import com.example.dormtracker.data.repository.FirebaseRepository
import com.example.dormtracker.databinding.ManageStudentsBinding
import com.example.dormtracker.trackerui.student.StudentAdapter
import com.example.dormtracker.utils.toast

class ManageStudentsActivity : AppCompatActivity() {

    private lateinit var binding: ManageStudentsBinding
    private var allStudents = listOf<Student>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ManageStudentsBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Setup Toolbar back navigation
        binding.toolbar.setNavigationOnClickListener {
            finish()
        }

        binding.recyclerView.layoutManager = LinearLayoutManager(this)

        // 🔍 Search Logic
        binding.search.addTextChangedListener {
            val query = it.toString().lowercase().trim()
            filterStudents(query)
        }

        // ➕ Add student
        binding.addBtn.setOnClickListener {
            startActivity(Intent(this, AddEditStudentActivity::class.java))
        }
    }

    override fun onStart() {
        super.onStart()
        loadStudents()
    }

    private fun loadStudents() {
        FirebaseRepository.getAllStudents { list, _ ->
            allStudents = list
            // Keep existing search filter if present
            val query = binding.search.text.toString().lowercase().trim()
            filterStudents(query)
        }
    }

    private fun filterStudents(query: String) {
        val filtered = if (query.isEmpty()) {
            allStudents
        } else {
            allStudents.filter { student ->
                student.name.lowercase().contains(query) ||
                        student.admissionNumber.lowercase().contains(query) ||
                        student.dorm.lowercase().contains(query)
            }
        }
        
        if (filtered.isEmpty()) {
            binding.emptyState.visibility = View.VISIBLE
            binding.recyclerView.visibility = View.GONE
        } else {
            binding.emptyState.visibility = View.GONE
            binding.recyclerView.visibility = View.VISIBLE
        }

        binding.recyclerView.adapter = StudentAdapter(filtered, ::editStudent, ::deleteStudent)
    }

    private fun editStudent(student: Student) {
        val intent = Intent(this, AddEditStudentActivity::class.java).apply {
            putExtra("student_adm", student.admissionNumber)
            putExtra("student_name", student.name)
            putExtra("student_dorm", student.dorm)
        }
        startActivity(intent)
    }

    private fun deleteStudent(student: Student) {
        AlertDialog.Builder(this)
            .setTitle(R.string.confirm_delete)
            .setMessage(getString(R.string.delete_confirmation_msg, student.name))
            .setPositiveButton(R.string.yes) { _, _ ->
                FirebaseRepository.deleteStudent(student.admissionNumber) { success ->
                    if (success) {
                        toast(getString(R.string.deleted_student, student.name))
                        loadStudents()
                    } else {
                        toast(getString(R.string.delete_failed, student.name))
                    }
                }
            }
            .setNegativeButton(R.string.no, null)
            .show()
    }
}
