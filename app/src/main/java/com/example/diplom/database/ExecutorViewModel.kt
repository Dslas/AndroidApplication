package com.example.diplom.database

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import android.util.Log
import com.example.diplom.network.RetrofitInstance
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class ExecutorViewModel : ViewModel() {
    val executorsDetails: MutableLiveData<List<ExecutorDetailsDto>> = MutableLiveData()
    val executorCategoryList: MutableLiveData<List<ExecutorCategory>> = MutableLiveData()
    val executorStatusList: MutableLiveData<List<ExecutorStatus>> = MutableLiveData()

    fun fetchExecutorCategories() {
        RetrofitInstance.api.getExecutorCategories().enqueue(object : Callback<List<ExecutorCategory>> {
            override fun onResponse(call: Call<List<ExecutorCategory>>, response: Response<List<ExecutorCategory>>) {
                if (response.isSuccessful) {
                    executorCategoryList.postValue(response.body() ?: emptyList())
                }
            }

            override fun onFailure(call: Call<List<ExecutorCategory>>, t: Throwable) {
                Log.e("ExecutorViewModel", "Ошибка: ${t.message}")
            }
        })
    }

    fun fetchExecutorStatuses() {
        RetrofitInstance.api.getExecutorStatuses().enqueue(object : Callback<List<ExecutorStatus>> {
            override fun onResponse(call: Call<List<ExecutorStatus>>, response: Response<List<ExecutorStatus>>) {
                if (response.isSuccessful) {
                    executorStatusList.postValue(response.body() ?: emptyList())
                }
            }

            override fun onFailure(call: Call<List<ExecutorStatus>>, t: Throwable) {
                Log.e("ExecutorViewModel", "Ошибка: ${t.message}")
            }
        })
    }

    fun fetchExecutors() {
        RetrofitInstance.api.getExecutorDetails().enqueue(object : Callback<List<ExecutorDetailsDto>> {
            override fun onResponse(call: Call<List<ExecutorDetailsDto>>, response: Response<List<ExecutorDetailsDto>>) {
                if (response.isSuccessful) {
                    executorsDetails.postValue(response.body())
                } else {
                    Log.e("ExecutorViewModel", "Ошибка при получении данных: ${response.message()}")
                }
            }

            override fun onFailure(call: Call<List<ExecutorDetailsDto>>, t: Throwable) {
                Log.e("ExecutorViewModel", "Ошибка: ${t.message}")
            }
        })
    }

    fun updateExecutor(executor: Executor) {
        RetrofitInstance.api.updateExecutor(executor.ID_Executor, executor).enqueue(object : Callback<Void> {
            override fun onResponse(call: Call<Void>, response: Response<Void>) {
                if (response.isSuccessful) {
                    fetchExecutors() // Обновите список после изменения исполнителя
                } else {
                    Log.e("ExecutorViewModel", "Ошибка при обновлении исполнителя: ${response.message()}")
                }
            }

            override fun onFailure(call: Call<Void>, t: Throwable) {
                Log.e("ExecutorViewModel", "Ошибка: ${t.message}")
            }
        })
    }

    fun addExecutor(executor: Executor) {
        RetrofitInstance.api.createExecutor(executor).enqueue(object : Callback<Executor> {
            override fun onResponse(call: Call<Executor>, response: Response<Executor>) {
                if (response.isSuccessful) {
                    fetchExecutors() // Обновление списка после добавления исполнителя
                } else {
                    Log.e("ExecutorViewModel", "Ошибка при добавлении исполнителя: ${response.message()}")
                }
            }

            override fun onFailure(call: Call<Executor>, t: Throwable) {
                Log.e("ExecutorViewModel", "Ошибка: ${t.message}")
            }
        })
    }
}
