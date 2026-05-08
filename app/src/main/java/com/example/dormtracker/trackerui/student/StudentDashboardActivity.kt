package com.example.dormtracker.trackerui.student

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.dormtracker.R
import com.example.dormtracker.data.model.LogEntry
import com.example.dormtracker.data.repository.FirebaseRepository
import com.example.dormtracker.databinding.StudentdashboardActivityBinding
import com.example.dormtracker.utils.toast

class StudentDashboardActivity : AppCompatActivity() {

    private lateinit var binding: StudentdashboardActivityBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = StudentdashboardActivityBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val adm = intent.getStringExtra("student_adm") ?: ""
        val name = intent.getStringExtra("student_name") ?: ""
        val dorm = intent.getStringExtra("student_dorm") ?: ""

        binding.welcomeText.text = getString(R.string.welcome_label) + ", $name"

        binding.checkInBtn.setOnClickListener {
            if (adm.isNotEmpty()) {
                val log = LogEntry(admissionNumber = adm, name = name, dorm = dorm, type = "IN")
                FirebaseRepository.logAction(log) { success ->
                    if (success) toast(getString(R.string.checked_in))
                    else toast(getString(R.string.check_in_failed))
                }
            }
        }

        binding.checkOutBtn.setOnClickListener {
            if (adm.isNotEmpty()) {
                val log = LogEntry(admissionNumber = adm, name = name, dorm = dorm, type = "OUT")
                FirebaseRepository.logAction(log) { success ->
                    if (success) toast(getString(R.string.checked_out))
                    else toast(getString(R.string.check_out_failed))
                }
            }
        }
    }
}