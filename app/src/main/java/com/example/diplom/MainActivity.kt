package com.example.diplom

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign // Импортируйте TextAlign
import androidx.compose.ui.unit.dp
import androidx.lifecycle.ViewModelProvider
import com.example.diplom.database.ProjectViewModel
import com.example.diplom.ui.theme.DiplomTheme

class MainActivity : ComponentActivity() {

    private lateinit var viewModel: ProjectViewModel // Объявляем переменную для ViewModel

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        viewModel = ViewModelProvider(this).get(ProjectViewModel::class.java) // Инициализация ViewModel
        viewModel.checkConnection() // Вызов метода проверки подключения

        setContent {
            DiplomTheme {
                MainScreen()
            }
        }
    }

    @Composable
    fun MainScreen() {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            verticalArrangement = Arrangement.SpaceBetween,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Заголовок
            Text(
                text = "Учёт Работ",
                style = MaterialTheme.typography.titleLarge,
                modifier = Modifier.padding(vertical = 28.dp)
            )

            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center,
            ) {
                // Изменяем размер кнопок на фиксированную ширину, а высота будет автоматической
                Button(
                    onClick = { startActivity(Intent(this@MainActivity, ProjectsActivity::class.java)) },
                    modifier = Modifier
                        .width(350.dp) // Установка фиксированной ширины
                        .padding(8.dp),
                    shape = RoundedCornerShape(8.dp), // Округление углов
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.primary)
                ) {
                    Text(text = "Проекты")
                }
                Button(
                    onClick = { startActivity(Intent(this@MainActivity, StagesActivity::class.java)) },
                    modifier = Modifier
                        .width(350.dp) // Установка фиксированной ширины
                        .padding(8.dp),
                    shape = RoundedCornerShape(8.dp), // Округление углов
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.primary)
                ) {
                    Text(text = "Этапы")
                }
                Button(
                    onClick = { startActivity(Intent(this@MainActivity, CostsActivity::class.java)) },
                    modifier = Modifier
                        .width(350.dp) // Установка фиксированной ширины
                        .padding(8.dp),
                    shape = RoundedCornerShape(8.dp), // Округление углов
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.primary)
                ) {
                    Text(text = "Затраты")
                }
                Button(
                    onClick = { startActivity(Intent(this@MainActivity, ExecutorsActivity::class.java)) },
                    modifier = Modifier
                        .width(350.dp) // Установка фиксированной ширины
                        .padding(8.dp),
                    shape = RoundedCornerShape(8.dp), // Округление углов
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.primary)
                ) {
                    Text(text = "Исполнители")
                }
            }

            // Подпись о разработчике
            Text(
                text = "Разработчик: Печёнкин Дмитрий Васильевич\nГруппа: И-43\nДата: 12:12:2024",
                style = MaterialTheme.typography.bodyMedium,
                modifier = Modifier.padding(vertical = 16.dp),
                textAlign = TextAlign.Center // Здесь теперь должно работать
            )
        }
    }
}
