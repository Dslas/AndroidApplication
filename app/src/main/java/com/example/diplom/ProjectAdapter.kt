package com.example.diplom

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.diplom.database.Project
import com.example.diplom.database.ProjectDetailsDto

class ProjectAdapter(private var projects: List<Project>, private val onEditClick: (Project) -> Unit) : RecyclerView.Adapter<ProjectAdapter.ProjectViewHolder>() {

    class ProjectViewHolder(itemView: View, private val onEditClick: (Project) -> Unit) : RecyclerView.ViewHolder(itemView) {
        private val textViewId: TextView = itemView.findViewById(R.id.textViewId)
        private val textViewName: TextView = itemView.findViewById(R.id.textViewName)
        private val textViewLocation: TextView = itemView.findViewById(R.id.textViewLocation)
        private val textViewCoordinates: TextView = itemView.findViewById(R.id.textViewCoordinates)
        private val textViewResponsible: TextView = itemView.findViewById(R.id.textViewResponsible)
        private val textViewPosition: TextView = itemView.findViewById(R.id.textViewPosition)
        private val textViewStatus: TextView = itemView.findViewById(R.id.textViewStatus)
        private val buttonEdit: Button = itemView.findViewById(R.id.buttonEdit)

        fun bind(project: Project) {
            textViewId.text = "Уникальный ID: ${project.ID_Project}"
            textViewName.text = "Наименование: ${project.Name}"
            textViewLocation.text = "Место: ${project.Location}"
            textViewCoordinates.text = "Координаты: ${project.Coordinates}"
            textViewResponsible.text = "Ответственный: ${project.Responsible}" // Здесь
            textViewPosition.text = "Должность: ${project.Position}" // И здесь
            textViewStatus.text = "Статус: ${project.Status}" // И здесь
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ProjectViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_project, parent, false)
        return ProjectViewHolder(view, onEditClick)
    }

    override fun onBindViewHolder(holder: ProjectViewHolder, position: Int) {
        holder.bind(projects[position])
    }

    override fun getItemCount(): Int = projects.size

    fun updateProjects(newProjects: List<Project>) {
        projects = newProjects
        notifyDataSetChanged()
    }
}
