package com.example.diplom.api

import com.example.diplom.database.Project
import com.example.diplom.database.Stage
import com.example.diplom.database.Executor
import com.example.diplom.database.Cost
import com.example.diplom.database.ProjectDetailsDto
import com.example.diplom.database.CostDetailsDto
import com.example.diplom.database.ExecutorDetailsDto
import com.example.diplom.database.ExecutorCategory
import com.example.diplom.database.ExecutorStatus
import retrofit2.Call
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Body
import retrofit2.http.PUT
import retrofit2.http.Path

interface ApiService {
    @GET("api/Projects")
    fun getProjects(): Call<List<Project>>

    @GET("api/Projects")
    fun getProjectDetails(): Call<List<ProjectDetailsDto>>

    @POST("api/Projects")
    fun createProject(@Body project: Project): Call<Project>

    @PUT("api/Projects/{id}")
    fun updateProject(@Path("id") id: Int, @Body project: Project): Call<Void>

    @GET("api/Stages")
    fun getStages(): Call<List<Stage>>

    @POST("api/Stages")
    fun createStage(@Body stage: Stage): Call<Stage>

    @PUT("api/Stages/{id}")
    fun updateStage(@Path("id") id: Int, @Body stage: Stage): Call<Void>

    @GET("api/Costs")
    fun getCosts(): Call<List<Cost>>

    @GET("api/Costs")
    fun getCostsDetails(): Call<List<CostDetailsDto>>

    @POST("api/Costs")
    fun createCost(@Body cost: Cost): Call<Cost>

    @PUT("api/Costs/{id}")
    fun updateCost(@Path("id") id: Int, @Body cost: Cost): Call<Void>

    @GET("api/Executors")
    fun getExecutors(): Call<List<Executor>>

    @GET("api/Executors")
    fun getExecutorDetails(): Call<List<ExecutorDetailsDto>>

    @POST("api/Executors")
    fun createExecutor(@Body executor: Executor): Call<Executor>

    @PUT("api/Executors/{id}")
    fun updateExecutor(@Path("id") id: Int, @Body executor: Executor): Call<Void>

    @GET("api/Executors/ExecutorCategory")
    fun getExecutorCategories(): Call<List<ExecutorCategory>>

    @GET("api/Executors/ExecutorStatus")
    fun getExecutorStatuses(): Call<List<ExecutorStatus>>

}
