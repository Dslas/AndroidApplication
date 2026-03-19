package com.example.diplom

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.activity.ComponentActivity
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.diplom.database.CostViewModel
import com.example.diplom.database.CostDetailsDto
import com.google.gson.Gson

class CostsActivity : ComponentActivity() {
    private lateinit var viewModel: CostViewModel
    private lateinit var adapter: CostAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_costs)

        // Инициализация ViewModel
        viewModel = ViewModelProvider(this).get(CostViewModel::class.java)

        // Инициализация адаптера с использованием нового DTO
        adapter = CostAdapter(listOf()) { costDto ->
            openEditCostActivity(costDto)
        }

        // Настройка RecyclerView
        val recyclerView = findViewById<RecyclerView>(R.id.recyclerViewCosts)
        recyclerView.layoutManager = LinearLayoutManager(this)
        recyclerView.adapter = adapter

        // Наблюдение за изменениями в списке затрат
        viewModel.costs.observe(this) { costs ->
            adapter.updateCosts(costs) // Обновление адаптера с новыми данными
        }

        // Вызов метода для получения затрат из ViewModel
        viewModel.fetchCosts()

        // Обработка нажатия на кнопку добавления затрат
        val buttonAddCost = findViewById<Button>(R.id.btnAddCost)
        buttonAddCost.setOnClickListener {
            openEditCostActivity(null) // Передаем null для нового объекта затрат
        }
    }

    // Метод для открытия активности редактирования затрат
    private fun openEditCostActivity(costDto: CostDetailsDto?) {
        val intent = Intent(this, EditCostActivity::class.java)
        val json = Gson().toJson(costDto) // Сериализация объекта в JSON строку
        intent.putExtra("cost", json) // Передаем JSON строку
        startActivity(intent)
    }
}
