package com.example.diplom.database

import android.os.Parcel
import android.os.Parcelable
import com.google.gson.Gson
import com.google.gson.annotations.SerializedName

data class ExecutorCategory(
    @SerializedName("id_executor_category") val ID_ExecutorCategory: Int,
    @SerializedName("category") val Category: String,
    @SerializedName("description") val Description: String
) : Parcelable {
    constructor(parcel: Parcel) : this(
        parcel.readInt(),
        parcel.readString() ?: "",
        parcel.readString() ?: ""
    )

    override fun writeToParcel(parcel: Parcel, flags: Int) {
        parcel.writeInt(ID_ExecutorCategory)
        parcel.writeString(Category)
        parcel.writeString(Description)
    }

    override fun describeContents(): Int {
        return 0
    }

    fun toJson(): String {
        return Gson().toJson(this)
    }

    override fun toString(): String {
        return Category // Возвращаем только категорию для отображения
    }

    companion object CREATOR : Parcelable.Creator<ExecutorCategory> {
        override fun createFromParcel(parcel: Parcel): ExecutorCategory {
            return ExecutorCategory(parcel)
        }

        override fun newArray(size: Int): Array<ExecutorCategory?> {
            return arrayOfNulls(size)
        }
    }
}
