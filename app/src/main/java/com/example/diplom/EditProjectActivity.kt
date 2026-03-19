package com.example.diplom

import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.EditText
import androidx.activity.ComponentActivity
import androidx.lifecycle.ViewModelProvider
import com.example.diplom.database.Project
import com.example.diplom.database.ProjectViewModel

class EditProjectActivity : ComponentActivity() {
    private lateinit var viewModel: ProjectViewModel
    private var project: Project? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_edit_project)

        viewModel = ViewModelProvider(this).get(ProjectViewModel::class.java)
        project = intent.getParcelableExtra("project")

        // Инициализация элементов интерфейса
        val editTextId = findViewById<EditText>(R.id.editTextId)
        val editTextName = findViewById<EditText>(R.id.editTextName)
        val editTextLocation = findViewById<EditText>(R.id.editTextLocation)
        val editTextCoordinates = findViewById<EditText>(R.id.editTextCoordinates)
        val editTextResponsible = findViewById<EditText>(R.id.editTextResponsible)
        val editTextPosition = findViewById<EditText>(R.id.editTextPosition)
        val editTextStatus = findViewById<EditText>(R.id.editTextStatus)

        // Заполнение полей данными существующего проекта, если он есть
        project?.let {
            editTextId.setText(it.ID_Project.toString())
            editTextName.setText(it.Name)
            editTextLocation.setText(it.Location)
            editTextCoordinates.setText(it.Coordinates)
            editTextResponsible.setText(it.Responsible)
            editTextPosition.setText(it.Position)
            editTextStatus.setText(it.Status)
        }

        // Обработка нажатия на кнопку "Сохранить"
        findViewById<Button>(R.id.buttonSave).setOnClickListener {
            if (project == null) {
                // Создание нового проекта
                project = Project(
                    editTextId.text.toString().toInt(),
                    editTextName.text.toString(),
                    editTextLocation.text.toString(),
                    editTextCoordinates.text.toString(),
                    editTextResponsible.text.toString(),
                    editTextPosition.text.toString(),
                    editTextStatus.text.toString()
                )
                viewModel.addProject(project!!)
            } else {
                // Обновление существующего проекта
                project?.apply {
                    ID_Project = editTextId.text.toString().toInt()
                    Name = editTextName.text.toString()
                    Location = editTextLocation.text.toString()
                    Coordinates = editTextCoordinates.text.toString()
                    Responsible = editTextResponsible.text.toString()
                    Position = editTextPosition.text.toString()
                    Status = editTextStatus.text.toString()
                }
                viewModel.updateProject(project!!)
            }
            finish() // Закрыть активность после сохранения
        }
    }
}
