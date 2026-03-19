package com.example.diplom

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.activity.ComponentActivity
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.diplom.database.StageViewModel
import com.example.diplom.database.Stage

class StagesActivity : ComponentActivity() {
    private lateinit var viewModel: StageViewModel
    private lateinit var adapter: StageAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_stages)

        viewModel = ViewModelProvider(this).get(StageViewModel::class.java)
        adapter = StageAdapter(listOf()) { stage ->
            openEditStageActivity(stage)
        }

        val recyclerView = findViewById<RecyclerView>(R.id.recyclerViewStages)
        recyclerView.layoutManager = LinearLayoutManager(this)
        recyclerView.adapter = adapter

        viewModel.stages.observe(this) { stages ->
            adapter.updateStages(stages)
        }

        viewModel.fetchStages() // Загрузка этапов

        val buttonAddStage = findViewById<Button>(R.id.btnAddStage)
        buttonAddStage.setOnClickListener {
            openEditStageActivity(null)
        }
    }

    private fun openEditStageActivity(stage: Stage?) {
        val intent = Intent(this, EditStageActivity::class.java)
        intent.putExtra("stage", stage)
        startActivity(intent)
    }
}
