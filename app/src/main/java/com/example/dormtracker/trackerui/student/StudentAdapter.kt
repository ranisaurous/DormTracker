package com.example.dormtracker.trackerui.student


import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.dormtracker.data.model.Student
import com.example.dormtracker.databinding.ItemStudentBinding

class StudentAdapter(
    private val students: List<Student>,
    private val onEdit: (Student) -> Unit,
    private val onDelete: (Student) -> Unit
) : RecyclerView.Adapter<StudentAdapter.ViewHolder>() {

    class ViewHolder(val binding: ItemStudentBinding) :
        RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemStudentBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val student = students[position]

        holder.binding.name.text = student.name
        holder.binding.adm.text = student.admissionNumber
        holder.binding.dorm.text = student.dorm

        holder.binding.editBtn.setOnClickListener {
            onEdit(student)
        }

        holder.binding.deleteBtn.setOnClickListener {
            onDelete(student)
        }
    }

    override fun getItemCount() = students.size
}