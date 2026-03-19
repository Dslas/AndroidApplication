package com.example.diplom.database

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import android.util.Log
import com.example.diplom.network.RetrofitInstance // Добавьте импорт для RetrofitInstance
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response
import com.example.diplom.database.ProjectDetailsDto

class ProjectViewModel : ViewModel() {
    val projects: MutableLiveData<List<Project>> = MutableLiveData()

    fun checkConnection() {
        RetrofitInstance.api.getProjects().enqueue(object : Callback<List<Project>> {
            override fun onResponse(call: Call<List<Project>>, response: Response<List<Project>>) {
                if (response.isSuccessful) {
                    Log.d("Connection", "Сервер доступен")
                } else {
                    Log.e("Connection", "Ошибка соединения: ${response.message()}")
                }
            }

            override fun onFailure(call: Call<List<Project>>, t: Throwable) {
                Log.e("Connection", "Ошибка: ${t.message}")
            }
        })
    }


    fun fetchProjects() {
        RetrofitInstance.api.getProjects().enqueue(object : Callback<List<Project>> {
            override fun onResponse(call: Call<List<Project>>, response: Response<List<Project>>) {
                if (response.isSuccessful) {
                    projects.postValue(response.body())
                } else {
                    Log.e("ProjectViewModel", "Ошибка при получении данных: ${response.message()}")
                }
            }

            override fun onFailure(call: Call<List<Project>>, t: Throwable) {
                Log.e("ProjectViewModel", "Ошибка: ${t.message}")
            }
        })
    }

    fun updateProject(project: Project) {
        RetrofitInstance.api.updateProject(project.ID_Project, project).enqueue(object : Callback<Void> {
            override fun onResponse(call: Call<Void>, response: Response<Void>) {
                if (response.isSuccessful) {
                    fetchProjects() // Обновите список после изменения проекта
                } else {
                    Log.e("ProjectViewModel", "Ошибка при обновлении проекта: ${response.message()}")
                }
            }

            override fun onFailure(call: Call<Void>, t: Throwable) {
                Log.e("ProjectViewModel", "Ошибка: ${t.message}")
            }
        })
    }


    fun addProject(project: Project) {
        RetrofitInstance.api.createProject(project).enqueue(object : Callback<Project> {
            override fun onResponse(call: Call<Project>, response: Response<Project>) {
                if (response.isSuccessful) {
                    fetchProjects() // Обновление списка после добавления проекта
                } else {
                    Log.e("ProjectViewModel", "Ошибка при добавлении проекта: ${response.message()}")
                }
            }

            override fun onFailure(call: Call<Project>, t: Throwable) {
                Log.e("ProjectViewModel", "Ошибка: ${t.message}")
            }
        })
    }
}
