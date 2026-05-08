package com.example.dormtracker.trackerui.logs

import android.graphics.Color
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.dormtracker.data.model.LogEntry
import com.example.dormtracker.databinding.ItemLogBinding
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class LogAdapter(private val logs: List<LogEntry>) :
    RecyclerView.Adapter<LogAdapter.ViewHolder>() {

    class ViewHolder(val binding: ItemLogBinding) :
        RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int) =
        ViewHolder(ItemLogBinding.inflate(LayoutInflater.from(parent.context), parent, false))

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val log = logs[position]
        holder.binding.nameText.text = log.name
        holder.binding.admText.text = log.admissionNumber
        holder.binding.dormText.text = log.dorm
        
        holder.binding.actionText.text = log.type
        if (log.type == "IN") {
            holder.binding.actionText.setTextColor(Color.parseColor("#1B5E20")) // School Green
        } else {
            holder.binding.actionText.setTextColor(Color.parseColor("#B71C1C")) // Deep Red
        }

        val sdf = SimpleDateFormat("dd MMM, hh:mm a", Locale.getDefault())
        holder.binding.timeText.text = sdf.format(Date(log.timestamp))
    }

    override fun getItemCount() = logs.size
}