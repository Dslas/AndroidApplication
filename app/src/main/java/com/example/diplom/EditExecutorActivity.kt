package com.example.diplom

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Spinner
import android.widget.ArrayAdapter
import androidx.activity.ComponentActivity
import androidx.lifecycle.ViewModelProvider
import com.example.diplom.database.Executor
import com.example.diplom.database.ExecutorDetailsDto
import com.example.diplom.database.ExecutorViewModel
import com.google.gson.Gson
import com.example.diplom.database.ExecutorCategory
import com.example.diplom.database.ExecutorStatus

class EditExecutorActivity : ComponentActivity() {
    private lateinit var viewModel: ExecutorViewModel
    private var executorDetailsDto: ExecutorDetailsDto? = null

    private lateinit var spinnerCategory: Spinner
    private lateinit var spinnerStatus: Spinner

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_edit_executor)

        viewModel = ViewModelProvider(this).get(ExecutorViewModel::class.java)

        // Получаем JSON строку из Intent
        val json = intent.getStringExtra("executor")
        executorDetailsDto = Gson().fromJson(json, ExecutorDetailsDto::class.java)

        // Инициализация элементов интерфейса
        val editTextFIO = findViewById<EditText>(R.id.editTextFIO)
        val editTextPosition = findViewById<EditText>(R.id.editTextPosition)
        val editTextPhone = findViewById<EditText>(R.id.editTextPhone)
        spinnerCategory = findViewById(R.id.spinnerCategory)
        spinnerStatus = findViewById(R.id.spinnerStatus)

        // Заполнение данных существующего исполнителя, если он есть
        executorDetailsDto?.let {
            editTextFIO.setText(it.FIO)
            editTextPosition.setText(it.Position)
            editTextPhone.setText(it.Phone)
        }

        // Получаем категории и статусы исполнителей
        fetchExecutorCategories()
        fetchExecutorStatuses()

        // Обработка нажатия на кнопку "Сохранить"
        findViewById<Button>(R.id.buttonSave).setOnClickListener {
            val selectedCategory = spinnerCategory.selectedItem as ExecutorCategory
            val selectedStatus = spinnerStatus.selectedItem as ExecutorStatus

            // Создаем или обновляем объект исполнителя
            if (executorDetailsDto == null) {
                // Создание нового исполнителя
                val newExecutor = Executor(
                    ID_Executor = 0,
                    FIO = editTextFIO.text.toString(),
                    Position = editTextPosition.text.toString(),
                    Phone = editTextPhone.text.toString(),
                    ID_ExecutorCategory = selectedCategory.ID_ExecutorCategory,
                    ID_ExecutorStatus = selectedStatus.ID_ExecutorStatus
                )
                viewModel.addExecutor(newExecutor)
            } else {
                // Обновление существующего исполнителя
                val updatedExecutor = Executor(
                    ID_Executor = executorDetailsDto!!.ID_Executor,
                    FIO = editTextFIO.text.toString(),
                    Position = editTextPosition.text.toString(),
                    Phone = editTextPhone.text.toString(),
                    ID_ExecutorCategory = selectedCategory.ID_ExecutorCategory,
                    ID_ExecutorStatus = selectedStatus.ID_ExecutorStatus
                )
                viewModel.updateExecutor(updatedExecutor)
            }
            finish() // Закрыть активность после сохранения
        }
    }

    private fun fetchExecutorCategories() {
        viewModel.fetchExecutorCategories() // Загружаем категории
        viewModel.executorCategoryList.observe(this) { categories ->
            val categoryAdapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, categories)
            categoryAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
            spinnerCategory.adapter = categoryAdapter

            // Устанавливаем выбранную категорию
            executorDetailsDto?.let {
                val position = categories.indexOfFirst { category -> category.Category == it.Category }
                if (position >= 0) {
                    spinnerCategory.setSelection(position)
                }
            }
        }
    }

    private fun fetchExecutorStatuses() {
        viewModel.fetchExecutorStatuses() // Загружаем статусы
        viewModel.executorStatusList.observe(this) { statuses ->
            val statusAdapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, statuses)
            statusAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
            spinnerStatus.adapter = statusAdapter

            // Устанавливаем выбранный статус
            executorDetailsDto?.let {
                val position = statuses.indexOfFirst { status -> status.Status == it.Status }
                if (position >= 0) {
                    spinnerStatus.setSelection(position)
                }
            }
        }
    }
}
