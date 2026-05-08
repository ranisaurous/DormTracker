package com.example.dormtracker.trackerui.logs

import android.os.Bundle
import android.view.View
import androidx.appcompat.app.AppCompatActivity
import androidx.core.widget.addTextChangedListener
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.dormtracker.data.model.LogEntry
import com.example.dormtracker.data.repository.FirebaseRepository
import com.example.dormtracker.databinding.LogsActivityBinding

class LogsActivity : AppCompatActivity() {

    private lateinit var binding: LogsActivityBinding
    private var allLogs = listOf<LogEntry>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = LogsActivityBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Setup Toolbar back navigation
        binding.toolbar.setNavigationOnClickListener {
            finish()
        }

        binding.recyclerView.layoutManager = LinearLayoutManager(this)

        loadLogs()

        // 🔍 Search Logic
        binding.search.addTextChangedListener {
            val query = it.toString().lowercase().trim()
            filterLogs(query)
        }
    }

    private fun loadLogs() {
        FirebaseRepository.getLogs { logs, _ ->
            // Sort logs by timestamp descending (newest first)
            allLogs = logs.sortedByDescending { it.timestamp }
            // Refresh display with current search query
            val query = binding.search.text.toString().lowercase().trim()
            filterLogs(query)
        }
    }

    private fun filterLogs(query: String) {
        val filtered = if (query.isEmpty()) {
            allLogs
        } else {
            allLogs.filter { log ->
                log.name.lowercase().contains(query) ||
                        log.admissionNumber.lowercase().contains(query) ||
                        log.dorm.lowercase().contains(query)
            }
        }

        if (filtered.isEmpty()) {
            binding.emptyState.visibility = View.VISIBLE
            binding.recyclerView.visibility = View.GONE
        } else {
            binding.emptyState.visibility = View.GONE
            binding.recyclerView.visibility = View.VISIBLE
        }

        binding.recyclerView.adapter = LogAdapter(filtered)
    }
}