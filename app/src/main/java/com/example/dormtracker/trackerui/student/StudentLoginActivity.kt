package com.example.dormtracker.trackerui.student

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.dormtracker.R
import com.example.dormtracker.data.repository.FirebaseRepository
import com.example.dormtracker.databinding.StudentloginActivityBinding
import com.example.dormtracker.utils.toast

class StudentLoginActivity : AppCompatActivity() {

    private lateinit var binding: StudentloginActivityBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = StudentloginActivityBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.loginBtn.setOnClickListener {
            val adm = binding.admNumber.text.toString().trim()
            val name = binding.name.text.toString().trim()

            FirebaseRepository.getStudent(adm) { student, _ ->
                if (student != null && student.name == name) {
                    val intent = Intent(this, StudentDashboardActivity::class.java).apply {
                        putExtra("student_adm", student.admissionNumber)
                        putExtra("student_name", student.name)
                        putExtra("student_dorm", student.dorm)
                    }
                    startActivity(intent)
                    finish()
                } else {
                    toast(getString(R.string.invalid_login))
                }
            }
        }
    }
}