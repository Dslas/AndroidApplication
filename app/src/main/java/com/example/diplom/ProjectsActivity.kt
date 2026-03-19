package com.example.diplom

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.activity.ComponentActivity
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.diplom.database.ProjectViewModel
import com.example.diplom.database.Project
import com.example.diplom.database.ProjectDetailsDto

class ProjectsActivity : ComponentActivity() {
    private lateinit var viewModel: ProjectViewModel
    private lateinit var adapter: ProjectAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_projects)

        viewModel = ViewModelProvider(this).get(ProjectViewModel::class.java)
        adapter = ProjectAdapter(listOf()) { project ->
            openEditProjectActivity(project)
        }

        val recyclerView = findViewById<RecyclerView>(R.id.recyclerViewProjects)
        recyclerView.layoutManager = LinearLayoutManager(this)
        recyclerView.adapter = adapter

        viewModel.projects.observe(this) { projects ->
            adapter.updateProjects(projects)
        }

        viewModel.fetchProjects()

        val buttonAddProject = findViewById<Button>(R.id.btnAddProject)
        buttonAddProject.setOnClickListener {
            openEditProjectActivity(null) // null для нового проекта
        }
    }

    private fun openEditProjectActivity(project: Project?) {
        val intent = Intent(this, EditProjectActivity::class.java)
        intent.putExtra("project", project)
        startActivity(intent)
    }
}

