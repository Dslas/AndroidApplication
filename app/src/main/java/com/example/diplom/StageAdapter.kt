package com.example.diplom

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.diplom.database.Stage

class StageAdapter(private var stages: List<Stage>, private val onEditClick: (Stage) -> Unit) : RecyclerView.Adapter<StageAdapter.StageViewHolder>() {

    class StageViewHolder(itemView: View, private val onEditClick: (Stage) -> Unit) : RecyclerView.ViewHolder(itemView) {
        private val textViewId: TextView = itemView.findViewById(R.id.textViewId)
        private val textViewProjectId: TextView = itemView.findViewById(R.id.textViewProjectId)
        private val textViewWorkId: TextView = itemView.findViewById(R.id.textViewWorkId)
        private val textViewStartDate: TextView = itemView.findViewById(R.id.textViewStartDate)
        private val textViewEndDate: TextView = itemView.findViewById(R.id.textViewEndDate)
        private val textViewResponsible: TextView = itemView.findViewById(R.id.textViewResponsible)
        private val textViewPosition: TextView = itemView.findViewById(R.id.textViewPosition)
        private val textViewStatus: TextView = itemView.findViewById(R.id.textViewStatus)
        private val textViewDescription: TextView = itemView.findViewById(R.id.textViewDescription)
        private val buttonEdit: Button = itemView.findViewById(R.id.buttonEdit)

        fun bind(stage: Stage) {
            textViewId.text = "ID: ${stage.ID_Stage}"
            textViewProjectId.text = "Проект ID: ${stage.ID_Project}"
            textViewWorkId.text = "Работа ID: ${stage.ID_Work}"
            textViewStartDate.text = "Дата начала: ${stage.Start_Date}"
            textViewEndDate.text = "Дата завершения: ${stage.End_Date}"
            textViewResponsible.text = "Работа ID: ${stage.Responsible_Stage}"
            textViewPosition.text = "Дата начала: ${stage.Position}"
            textViewStatus.text = "Дата завершения: ${stage.Status}"
            textViewDescription.text = "Дата начала: ${stage.Description}"
            buttonEdit.setOnClickListener { onEditClick(stage) }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): StageViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_stage, parent, false)
        return StageViewHolder(view, onEditClick)
    }

    override fun onBindViewHolder(holder: StageViewHolder, position: Int) {
        holder.bind(stages[position])
    }

    override fun getItemCount(): Int = stages.size

    fun updateStages(newStages: List<Stage>) {
        stages = newStages
        notifyDataSetChanged()
    }
}
