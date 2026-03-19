package com.example.diplom.database

import com.google.gson.annotations.SerializedName

data class ProjectDetailsDto(
    @SerializedName("iD_Project") var ID_Project: Int,
    @SerializedName("name") var Name: String,
    @SerializedName("location") var Location: String,
    @SerializedName("coordinates") var Coordinates: String,
    @SerializedName("responsibleFIO") var ResponsibleFIO: String,
    @SerializedName("responsiblePosition") var ResponsiblePosition: String,
    @SerializedName("status") var Status: String
)
