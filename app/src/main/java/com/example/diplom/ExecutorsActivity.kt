package com.example.diplom

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.AdapterView
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.Spinner
import androidx.activity.ComponentActivity
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.diplom.database.ExecutorDetailsDto
import com.example.diplom.database.ExecutorViewModel
import com.google.gson.Gson

class ExecutorsActivity : ComponentActivity() {
    private lateinit var viewModel: ExecutorViewModel
    private lateinit var adapter: ExecutorAdapter
    private lateinit var spinnerCategoryFilter: Spinner
    private lateinit var spinnerStatusFilter: Spinner
    private var originalExecutorsList: List<ExecutorDetailsDto> = emptyList()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_executors)

        viewModel = ViewModelProvider(this).get(ExecutorViewModel::class.java)

        // Инициализация адаптера
        adapter = ExecutorAdapter(listOf()) { executor ->
            openEditExecutorActivity(executor)
        }

        // Настройка RecyclerView
        val recyclerView = findViewById<RecyclerView>(R.id.recyclerViewExecutors)
        recyclerView.layoutManager = LinearLayoutManager(this)
        recyclerView.adapter = adapter

        // Инициализация элементов фильтрации
        spinnerCategoryFilter = findViewById(R.id.spinnerCategoryFilter)
        spinnerStatusFilter = findViewById(R.id.spinnerStatusFilter)
        val btnResetFilter = findViewById<Button>(R.id.btnResetFilter)

        // Наблюдение за данными
        viewModel.executorsDetails.observe(this) { executors ->
            originalExecutorsList = executors
            adapter.updateExecutors(executors)
        }

        viewModel.executorCategoryList.observe(this) { categories ->
            val categoryAdapter = ArrayAdapter(
                this,
                android.R.layout.simple_spinner_item,
                listOf("Все категории") + categories.map { it.Category }
            )
            categoryAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
            spinnerCategoryFilter.adapter = categoryAdapter
        }

        viewModel.executorStatusList.observe(this) { statuses ->
            val statusAdapter = ArrayAdapter(
                this,
                android.R.layout.simple_spinner_item,
                listOf("Все статусы") + statuses.map { it.Status }
            )
            statusAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
            spinnerStatusFilter.adapter = statusAdapter
        }

        // Загрузка данных
        viewModel.fetchExecutors()
        viewModel.fetchExecutorCategories()
        viewModel.fetchExecutorStatuses()

        // Обработчики событий
        spinnerCategoryFilter.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
            override fun onItemSelected(parent: AdapterView<*>?, view: View?, position: Int, id: Long) {
                if (position > 0) { // Не "Все категории"
                    filterExecutors()
                } else if (spinnerStatusFilter.selectedItemPosition == 0) {
                    // Если выбраны "Все категории" и "Все статусы"
                    adapter.updateExecutors(originalExecutorsList)
                }
            }

            override fun onNothingSelected(parent: AdapterView<*>?) {}
        }

        spinnerStatusFilter.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
            override fun onItemSelected(parent: AdapterView<*>?, view: View?, position: Int, id: Long) {
                if (position > 0) { // Не "Все статусы"
                    filterExecutors()
                } else if (spinnerCategoryFilter.selectedItemPosition == 0) {
                    // Если выбраны "Все категории" и "Все статусы"
                    adapter.updateExecutors(originalExecutorsList)
                }
            }

            override fun onNothingSelected(parent: AdapterView<*>?) {}
        }

        btnResetFilter.setOnClickListener {
            spinnerCategoryFilter.setSelection(0)
            spinnerStatusFilter.setSelection(0)
            adapter.updateExecutors(originalExecutorsList)
        }

        // Кнопка добавления исполнителя
        val buttonAddExecutor = findViewById<Button>(R.id.btnAddExecutor)
        buttonAddExecutor.setOnClickListener {
            openEditExecutorActivity(null)
        }
    }

    private fun filterExecutors() {
        val categoryPosition = spinnerCategoryFilter.selectedItemPosition
        val statusPosition = spinnerStatusFilter.selectedItemPosition

        val filteredList = originalExecutorsList.filter { executor ->
            (categoryPosition <= 0 || executor.Category == spinnerCategoryFilter.selectedItem.toString()) &&
                    (statusPosition <= 0 || executor.Status == spinnerStatusFilter.selectedItem.toString())
        }

        adapter.updateExecutors(filteredList)
    }

    private fun openEditExecutorActivity(executor: ExecutorDetailsDto?) {
        val intent = Intent(this, EditExecutorActivity::class.java)
        val json = Gson().toJson(executor)
        intent.putExtra("executor", json)
        startActivity(intent)
    }
}