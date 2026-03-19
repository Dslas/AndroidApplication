package com.example.diplom

import android.app.DatePickerDialog
import android.os.Bundle
import android.util.Log
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.DatePicker
import android.widget.EditText
import android.widget.Spinner
import androidx.activity.ComponentActivity
import androidx.lifecycle.ViewModelProvider
import com.example.diplom.database.Cost
import com.example.diplom.database.CostViewModel
import com.example.diplom.database.CostDetailsDto
import com.example.diplom.database.ProjectViewModel
import com.google.gson.Gson
import java.util.*
import java.math.BigDecimal

class EditCostActivity : ComponentActivity() {
    private lateinit var viewModel: CostViewModel
    private lateinit var projectViewModel: ProjectViewModel
    private var cost: Cost? = null
    private var costDetailsDto: CostDetailsDto? = null

    private lateinit var projectSpinner: Spinner
    private lateinit var editTextEndDate: EditText
    private lateinit var editTextPlannedDate: EditText
    private lateinit var editTextLastUpdated: EditText
    private lateinit var editTextPaymentDate: EditText

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_edit_cost)

        viewModel = ViewModelProvider(this).get(CostViewModel::class.java)
        projectViewModel = ViewModelProvider(this).get(ProjectViewModel::class.java)

        // Получаем JSON строку из Intent
        val json = intent.getStringExtra("cost")
        costDetailsDto = Gson().fromJson(json, CostDetailsDto::class.java) // Десериализация JSON строки

        val editTextSum = findViewById<EditText>(R.id.editTextSum)
        val editTextDescription = findViewById<EditText>(R.id.editTextDescription)

        // Инициализация EditText для даты
        editTextEndDate = findViewById(R.id.editTextEndDate)
        editTextPlannedDate = findViewById(R.id.editTextPlannedDate)
        editTextLastUpdated = findViewById(R.id.editTextLastUpdated)
        editTextPaymentDate = findViewById(R.id.editTextPaymentDate)

        // Установка слушателей для открытия DatePicker
        setupDatePicker(editTextEndDate)
        setupDatePicker(editTextPlannedDate)
        setupDatePicker(editTextLastUpdated)
        setupDatePicker(editTextPaymentDate)

        projectSpinner = findViewById(R.id.spinnerProjects)

        projectViewModel.fetchProjects()
        projectViewModel.projects.observe(this) { projects ->
            val projectNames = projects.map { it.Name }
            val adapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, projectNames)
            adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
            projectSpinner.adapter = adapter

            costDetailsDto?.let {
                editTextSum.setText(it.TotalAmount.toString())
                editTextDescription.setText(it.Description)

                // Установка выбранного проекта в Spinner
                val position = projectNames.indexOf(it.ProjectName)
                if (position >= 0) {
                    projectSpinner.setSelection(position)
                }
            }
        }

        findViewById<Button>(R.id.buttonSave).setOnClickListener {
            val selectedProjectName = projectSpinner.selectedItem.toString()
            val selectedProject = projectViewModel.projects.value?.find { it.Name == selectedProjectName }
            val projectId = selectedProject?.ID_Project ?: 0 // Получаем ID проекта

            if (projectId <= 0) {
                Log.e("EditCostActivity", "ID проекта не найден")
                return@setOnClickListener
            }

            // Создание или обновление объекта затрат
            if (cost == null) {
                cost = Cost(
                    ID_Cost = 0, // ID будет присвоен автоматически
                    ID_Project = projectId,
                    TotalAmount = BigDecimal(editTextSum.text.toString()),
                    Description = editTextDescription.text.toString(),
                    End_Date = editTextEndDate.text.toString(),
                    Planned_Date = editTextPlannedDate.text.toString(),
                    Last_Updated = editTextLastUpdated.text.toString(),
                    Payment_Date = editTextPaymentDate.text.toString()
                )
                viewModel.addCost(cost!!) // Добавляем новый объект затрат
            } else {
                cost?.apply {
                    ID_Project = projectId // Обновляем ID проекта
                    TotalAmount = BigDecimal(editTextSum.text.toString())
                    Description = editTextDescription.text.toString()
                    End_Date = editTextEndDate.text.toString()
                    Planned_Date = editTextPlannedDate.text.toString()
                    Last_Updated = editTextLastUpdated.text.toString()
                    Payment_Date = editTextPaymentDate.text.toString()
                }
                viewModel.updateCost(cost!!) // Обновляем существующий объект затрат
            }
            finish() // Закрываем активность после сохранения
        }
    }

    private fun setupDatePicker(editText: EditText) {
        editText.setOnClickListener {
            val calendar = Calendar.getInstance()
            val year = calendar.get(Calendar.YEAR)
            val month = calendar.get(Calendar.MONTH)
            val day = calendar.get(Calendar.DAY_OF_MONTH)

            val datePickerDialog = DatePickerDialog(this, { _: DatePicker, selectedYear: Int, selectedMonth: Int, selectedDay: Int ->
                // Форматируем дату в нужный формат
                val formattedDate = String.format("%04d-%02d-%02d", selectedYear, selectedMonth + 1, selectedDay)
                editText.setText(formattedDate)
            }, year, month, day)

            datePickerDialog.show()
        }
    }
}

