package com.example.diplom.database

import android.os.Parcel
import android.os.Parcelable
import com.google.gson.Gson
import com.google.gson.annotations.SerializedName

data class Executor(
    @SerializedName("iD_Executor") var ID_Executor: Int,
    @SerializedName("fio") var FIO: String,
    @SerializedName("position") var Position: String,
    @SerializedName("phone") var Phone: String,
    @SerializedName("ID_ExecutorCategory") var ID_ExecutorCategory: Int,
    @SerializedName("ID_ExecutorStatus") var ID_ExecutorStatus: Int
) : Parcelable {
    constructor(parcel: Parcel) : this(
        parcel.readInt(),
        parcel.readString() ?: "",
        parcel.readString() ?: "",
        parcel.readString() ?: "",
        parcel.readInt(), // Добавьте это для ID_ExecutorCategory
        parcel.readInt()  // Добавьте это для ID_ExecutorStatus
    )

    override fun writeToParcel(parcel: Parcel, flags: Int) {
        parcel.writeInt(ID_Executor)
        parcel.writeString(FIO)
        parcel.writeString(Position)
        parcel.writeString(Phone)
        parcel.writeInt(ID_ExecutorCategory) // Добавьте это для записи ID_ExecutorCategory
        parcel.writeInt(ID_ExecutorStatus) // Добавьте это для записи ID_ExecutorStatus
    }

    override fun describeContents(): Int {
        return 0
    }

    companion object CREATOR : Parcelable.Creator<Executor> {
        override fun createFromParcel(parcel: Parcel): Executor {
            return Executor(parcel)
        }

        override fun newArray(size: Int): Array<Executor?> {
            return arrayOfNulls(size)
        }
    }
}
