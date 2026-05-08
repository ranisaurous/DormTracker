package com.example.dormtracker

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.dormtracker.databinding.MainActivityBinding
import com.example.dormtracker.trackerui.admin.AdminLoginActivity
import com.example.dormtracker.trackerui.student.StudentLoginActivity

class MainActivity : AppCompatActivity() {

    private lateinit var binding: MainActivityBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Initialize ViewBinding
        binding = MainActivityBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Open Student Login
        binding.studentBtn.setOnClickListener {
            startActivity(
                Intent(this, StudentLoginActivity::class.java)
            )
        }

        // Open Admin Login
        binding.adminBtn.setOnClickListener {
            startActivity(
                Intent(this, AdminLoginActivity::class.java)
            )
        }
    }
}