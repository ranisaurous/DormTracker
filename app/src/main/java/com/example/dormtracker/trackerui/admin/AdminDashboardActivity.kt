package com.example.dormtracker.trackerui.admin

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.dormtracker.R
import com.example.dormtracker.data.repository.FirebaseRepository
import com.example.dormtracker.databinding.AdminDashboardBinding
import com.google.firebase.auth.FirebaseAuth

class AdminDashboardActivity : AppCompatActivity() {

    private lateinit var binding: AdminDashboardBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        
        // Initialize ViewBinding
        binding = AdminDashboardBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Setup Toolbar Menu
        binding.toolbar.setOnMenuItemClickListener { menuItem ->
            when (menuItem.itemId) {
                R.id.action_logout -> {
                    FirebaseAuth.getInstance().signOut()
                    startActivity(Intent(this, AdminLoginActivity::class.java))
                    finish()
                    true
                }
                else -> false
            }
        }

        // Navigate to Manage Students
        binding.manageStudents.setOnClickListener {
            startActivity(Intent(this, ManageStudentsActivity::class.java))
        }

        // View Logs
        binding.viewLogs.setOnClickListener {
            startActivity(Intent(this, com.example.dormtracker.trackerui.logs.LogsActivity::class.java))
        }

        loadStats()
    }

    override fun onStart() {
        super.onStart()
        loadStats()
    }

    private fun loadStats() {
        FirebaseRepository.getAllStudents { students, _ ->
            val total = students.size
            val inDorm = students.count { it.status == "IN" }
            val outDorm = total - inDorm

            val stats = """
                Total Students: $total
                Students IN: $inDorm
                Students OUT: $outDorm
            """.trimIndent()

            binding.statsText.text = stats
        }
    }
}
