package com.example.diplom.database

import android.os.Parcel
import android.os.Parcelable
import com.google.gson.Gson
import com.google.gson.annotations.SerializedName

data class ExecutorStatus(
    @SerializedName("id_executor_status") val ID_ExecutorStatus: Int,
    @SerializedName("status") val Status: String,
    @SerializedName("description") val Description: String
) : Parcelable {
    constructor(parcel: Parcel) : this(
        parcel.readInt(),
        parcel.readString() ?: "",
        parcel.readString() ?: ""
    )

    override fun writeToParcel(parcel: Parcel, flags: Int) {
        parcel.writeInt(ID_ExecutorStatus)
        parcel.writeString(Status)
        parcel.writeString(Description)
    }

    override fun describeContents(): Int {
        return 0
    }

    fun toJson(): String {
        return Gson().toJson(this)
    }

    override fun toString(): String {
        return Status // Возвращаем только статус для отображения
    }

    companion object CREATOR : Parcelable.Creator<ExecutorStatus> {
        override fun createFromParcel(parcel: Parcel): ExecutorStatus {
            return ExecutorStatus(parcel)
        }

        override fun newArray(size: Int): Array<ExecutorStatus?> {
            return arrayOfNulls(size)
        }
    }
}
