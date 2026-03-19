package com.example.diplom.database

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import android.util.Log
import com.example.diplom.network.RetrofitInstance
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class CostViewModel : ViewModel() {
    val costs: MutableLiveData<List<CostDetailsDto>> = MutableLiveData()

    fun fetchCosts() {
        RetrofitInstance.api.getCostsDetails().enqueue(object : Callback<List<CostDetailsDto>> {
            override fun onResponse(call: Call<List<CostDetailsDto>>, response: Response<List<CostDetailsDto>>) {
                if (response.isSuccessful) {
                    costs.postValue(response.body() ?: emptyList())
                } else {
                    Log.e("CostViewModel", "Ошибка при получении данных: ${response.message()}")
                }
            }

            override fun onFailure(call: Call<List<CostDetailsDto>>, t: Throwable) {
                Log.e("CostViewModel", "Ошибка: ${t.message}")
            }
        })
    }

    fun addCost(cost: Cost) {
        RetrofitInstance.api.createCost(cost).enqueue(object : Callback<Cost> {
            override fun onResponse(call: Call<Cost>, response: Response<Cost>) {
                if (response.isSuccessful) {
                    fetchCosts() // Обновляем список после добавления
                } else {
                    Log.e("CostViewModel", "Ошибка при добавлении затрат: ${response.message()}")
                }
            }

            override fun onFailure(call: Call<Cost>, t: Throwable) {
                Log.e("CostViewModel", "Ошибка: ${t.message}")
            }
        })
    }

    fun updateCost(cost: Cost) {
        RetrofitInstance.api.updateCost(cost.ID_Cost, cost).enqueue(object : Callback<Void> {
            override fun onResponse(call: Call<Void>, response: Response<Void>) {
                if (response.isSuccessful) {
                    fetchCosts() // Обновляем список после изменения
                } else {
                    Log.e("CostViewModel", "Ошибка при обновлении затрат: ${response.message()}")
                }
            }

            override fun onFailure(call: Call<Void>, t: Throwable) {
                Log.e("CostViewModel", "Ошибка: ${t.message}")
            }
        })
    }
}
