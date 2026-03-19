package com.example.diplom.database

import android.os.Parcel
import android.os.Parcelable
import com.google.gson.Gson
import com.google.gson.annotations.SerializedName
import java.math.BigDecimal

data class Cost(
    @SerializedName("iD_Cost") var ID_Cost: Int,
    @SerializedName("iD_Project") var ID_Project: Int,
    @SerializedName("totalAmount") var TotalAmount: BigDecimal, // Измените на BigDecimal
    @SerializedName("description") var Description: String,
    @SerializedName("end_Date") var End_Date: String,
    @SerializedName("planned_Date") var Planned_Date: String,
    @SerializedName("last_Updated") var Last_Updated: String,
    @SerializedName("payment_Date") var Payment_Date: String
) : Parcelable {
    constructor(parcel: Parcel) : this(
        parcel.readInt(),
        parcel.readInt(),
        BigDecimal(parcel.readString() ?: "0"), // Измените на BigDecimal
        parcel.readString() ?: "",
        parcel.readString() ?: "",
        parcel.readString() ?: "",
        parcel.readString() ?: "",
        parcel.readString() ?: ""
    )

    override fun writeToParcel(parcel: Parcel, flags: Int) {
        parcel.writeInt(ID_Cost)
        parcel.writeInt(ID_Project)
        parcel.writeString(TotalAmount.toString()) // Измените на toString
        parcel.writeString(Description)
        parcel.writeString(End_Date)
        parcel.writeString(Planned_Date)
        parcel.writeString(Last_Updated)
        parcel.writeString(Payment_Date)
    }

    override fun describeContents(): Int {
        return 0
    }

    fun toJson(): String {
        return Gson().toJson(this)
    }

    companion object CREATOR : Parcelable.Creator<Cost> {
        override fun createFromParcel(parcel: Parcel): Cost {
            return Cost(parcel)
        }

        override fun newArray(size: Int): Array<Cost?> {
            return arrayOfNulls(size)
        }
    }
}
