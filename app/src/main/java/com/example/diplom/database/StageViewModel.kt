package com.example.diplom.database

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import android.util.Log
import com.example.diplom.network.RetrofitInstance
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class StageViewModel : ViewModel() {
    val stages: MutableLiveData<List<Stage>> = MutableLiveData()

    fun fetchStages() {
        RetrofitInstance.api.getStages().enqueue(object : Callback<List<Stage>> {
            override fun onResponse(call: Call<List<Stage>>, response: Response<List<Stage>>) {
                if (response.isSuccessful) {
                    stages.postValue(response.body())
                } else {
                    Log.e("StageViewModel", "Ошибка при получении данных: ${response.message()}")
                }
            }

            override fun onFailure(call: Call<List<Stage>>, t: Throwable) {
                Log.e("StageViewModel", "Ошибка: ${t.message}")
            }
        })
    }

    fun addStage(stage: Stage) {
        RetrofitInstance.api.createStage(stage).enqueue(object : Callback<Stage> {
            override fun onResponse(call: Call<Stage>, response: Response<Stage>) {
                if (response.isSuccessful) {
                    fetchStages()
                } else {
                    Log.e("StageViewModel", "Ошибка при добавлении этапа: ${response.message()}")
                }
            }

            override fun onFailure(call: Call<Stage>, t: Throwable) {
                Log.e("StageViewModel", "Ошибка: ${t.message}")
            }
        })
    }

    fun updateStage(stage: Stage) {
        RetrofitInstance.api.updateStage(stage.ID_Stage, stage).enqueue(object : Callback<Void> {
            override fun onResponse(call: Call<Void>, response: Response<Void>) {
                if (response.isSuccessful) {
                    fetchStages()
                } else {
                    Log.e("StageViewModel", "Ошибка при обновлении этапа: ${response.message()}")
                }
            }

            override fun onFailure(call: Call<Void>, t: Throwable) {
                Log.e("StageViewModel", "Ошибка: ${t.message}")
            }
        })
    }
}
