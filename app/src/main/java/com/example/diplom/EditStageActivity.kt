package com.example.diplom

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.activity.ComponentActivity
import androidx.lifecycle.ViewModelProvider
import com.example.diplom.database.Stage
import com.example.diplom.database.StageViewModel

class EditStageActivity : ComponentActivity() {
    private lateinit var viewModel: StageViewModel
    private var stage: Stage? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_edit_stage)

        viewModel = ViewModelProvider(this).get(StageViewModel::class.java)
        stage = intent.getParcelableExtra("stage")

        // Инициализация элементов интерфейса
        val editTextId = findViewById<EditText>(R.id.editTextId)
        val editTextProjectId = findViewById<EditText>(R.id.editTextProjectId)
        val editTextWorkId = findViewById<EditText>(R.id.editTextWorkId)
        val editTextStartDate = findViewById<EditText>(R.id.editTextStartDate)
        val editTextEndDate = findViewById<EditText>(R.id.editTextEndDate)
        val editTextResponsible = findViewById<EditText>(R.id.editTextResponsible)
        val editTextPosition = findViewById<EditText>(R.id.editTextPosition)
        val editTextStatus = findViewById<EditText>(R.id.editTextStatus)
        val editTextDescription = findViewById<EditText>(R.id.editTextDescription)

        // Заполнение полей данными существующего этапа, если он есть
        stage?.let {
            editTextId.setText(it.ID_Stage.toString())
            editTextProjectId.setText(it.ID_Project.toString())
            editTextWorkId.setText(it.ID_Work.toString())
            editTextStartDate.setText(it.Start_Date)
            editTextEndDate.setText(it.End_Date)
            editTextResponsible.setText(it.Responsible_Stage)
            editTextPosition.setText(it.Position)
            editTextStatus.setText(it.Status)
            editTextDescription.setText(it.Description) // Заполнение описания
        }

        // Обработка нажатия на кнопку "Сохранить"
        findViewById<Button>(R.id.buttonSave).setOnClickListener {
            if (stage == null) {
                // Создание нового этапа
                stage = Stage(
                    editTextId.text.toString().toInt(),
                    editTextProjectId.text.toString().toInt(),
                    editTextWorkId.text.toString().toInt(),
                    editTextStartDate.text.toString(),
                    editTextEndDate.text.toString(),
                    editTextResponsible.text.toString(),
                    editTextPosition.text.toString(),
                    editTextStatus.text.toString(),
                    editTextDescription.text.toString() // Описание
                )
                viewModel.addStage(stage!!)
            } else {
                // Обновление существующего этапа
                stage?.apply {
                    ID_Stage = editTextId.text.toString().toInt()
                    ID_Project = editTextProjectId.text.toString().toInt()
                    ID_Work = editTextWorkId.text.toString().toInt()
                    Start_Date = editTextStartDate.text.toString()
                    End_Date = editTextEndDate.text.toString()
                    Responsible_Stage = editTextResponsible.text.toString()
                    Position = editTextPosition.text.toString()
                    Status = editTextStatus.text.toString()
                    Description = editTextDescription.text.toString() // Описание
                }
                viewModel.updateStage(stage!!)
            }
            finish() // Закрыть активность после сохранения
        }
    }
}
