package com.example.diplom.database

import android.icu.text.DecimalFormat
import com.google.gson.annotations.SerializedName
import java.math.BigDecimal

data class ExecutorDetailsDto(
    @SerializedName("iD_Executor") val ID_Executor: Int,
    @SerializedName("fio") val FIO: String,
    @SerializedName("position") val Position: String,
    @SerializedName("phone") val Phone: String,
    @SerializedName("category") val Category: String,
    @SerializedName("status") val Status: String,
    @SerializedName("ID_ExecutorCategory") val ID_ExecutorCategory: Int, // добавьте это поле
    @SerializedName("ID_ExecutorStatus") val ID_ExecutorStatus: Int // добавьте это поле
)

