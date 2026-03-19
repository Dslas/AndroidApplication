package com.example.diplom

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.diplom.database.Executor
import com.example.diplom.database.ExecutorDetailsDto

class ExecutorAdapter(private var executors: List<ExecutorDetailsDto>, private val onEditClick: (ExecutorDetailsDto) -> Unit) : RecyclerView.Adapter<ExecutorAdapter.ExecutorViewHolder>() {

    class ExecutorViewHolder(itemView: View, private val onEditClick: (ExecutorDetailsDto) -> Unit) : RecyclerView.ViewHolder(itemView) {
        private val textViewFIO: TextView = itemView.findViewById(R.id.textViewFIO)
        private val textViewPosition: TextView = itemView.findViewById(R.id.textViewPosition)
        private val textViewPhone: TextView = itemView.findViewById(R.id.textViewPhone)
        private val textViewCategory: TextView = itemView.findViewById(R.id.textViewCategory)
        private val textViewStatus: TextView = itemView.findViewById(R.id.textViewStatus)
        private val buttonEdit: Button = itemView.findViewById(R.id.buttonEdit)

        fun bind(executor: ExecutorDetailsDto) {
            textViewFIO.text = "ФИО: ${executor.FIO}"
            textViewPosition.text = "Должность: ${executor.Position}"
            textViewPhone.text = "Телефон: ${executor.Phone}"
            textViewCategory.text = "Категория: ${executor.Category}"
            textViewStatus.text = "Статус: ${executor.Status}"
            buttonEdit.setOnClickListener { onEditClick(executor) }
        }
    }


    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ExecutorViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_executor, parent, false)
        return ExecutorViewHolder(view, onEditClick)
    }

    override fun onBindViewHolder(holder: ExecutorViewHolder, position: Int) {
        holder.bind(executors[position])
    }

    override fun getItemCount(): Int = executors.size

    fun updateExecutors(newExecutors: List<ExecutorDetailsDto>) {
        executors = newExecutors
        notifyDataSetChanged()
    }
}
