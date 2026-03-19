package com.example.diplom.database

import android.icu.text.DecimalFormat
import com.google.gson.annotations.SerializedName
import java.math.BigDecimal

data class CostDetailsDto(
    @SerializedName("iD_Cost") val ID_Cost: Int,
    @SerializedName("projectName") val ProjectName: String,
    @SerializedName("totalAmount") val TotalAmount: BigDecimal, // Измените на BigDecimal
    @SerializedName("description") val Description: String,
    @SerializedName("end_Date") val End_Date: String,
    @SerializedName("planned_Date") val Planned_Date: String,
    @SerializedName("last_Update") val Last_Update: String,
    @SerializedName("payment_Date") val Payment_Date: String
)


