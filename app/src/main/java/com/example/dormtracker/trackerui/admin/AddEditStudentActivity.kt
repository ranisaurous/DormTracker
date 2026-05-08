package com.example.dormtracker.trackerui.admin


import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.dormtracker.R
import com.example.dormtracker.data.model.Student
import com.example.dormtracker.data.repository.FirebaseRepository
import com.example.dormtracker.databinding.AddEditStudentBinding
import com.example.dormtracker.utils.toast

class AddEditStudentActivity : AppCompatActivity() {

    private lateinit var binding: AddEditStudentBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = AddEditStudentBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val isEdit = intent.hasExtra("student_adm")
        if (isEdit) {
            binding.adm.setText(intent.getStringExtra("student_adm"))
            binding.adm.isEnabled = false // Cannot change ID
            binding.name.setText(intent.getStringExtra("student_name"))
            binding.dorm.setText(intent.getStringExtra("student_dorm"))
            binding.saveBtn.text = getString(R.string.update_label)
        }

        binding.saveBtn.setOnClickListener {
            val adm = binding.adm.text.toString().trim()
            val name = binding.name.text.toString().trim()
            val dorm = binding.dorm.text.toString().trim()

            if (adm.isEmpty() || name.isEmpty() || dorm.isEmpty()) {
                toast(getString(R.string.fill_all_fields))
                return@setOnClickListener
            }

            val student = Student(adm, name, dorm)

            FirebaseRepository.addStudent(student) { success, _ ->
                if (success) {
                    val message = if (isEdit) getString(R.string.student_updated) else getString(R.string.student_saved)
                    toast(message)
                    finish()
                } else {
                    toast(getString(R.string.failed_to_save_student))
                }
            }
        }
    }
}
