package com.example.diplom.database

import android.os.Parcel
import android.os.Parcelable
import com.google.gson.Gson
import com.google.gson.annotations.SerializedName
import java.util.Date

data class Stage(
    @SerializedName("iD_Stage") var ID_Stage: Int,
    @SerializedName("iD_Project") var ID_Project: Int,
    @SerializedName("iD_Work") var ID_Work: Int,
    @SerializedName("start_Date") var Start_Date: String,
    @SerializedName("end_Date") var End_Date: String,
    @SerializedName("responsible_Stage") var Responsible_Stage: String,
    @SerializedName("position") var Position: String,
    @SerializedName("status") var Status: String,
    @SerializedName("description") var Description: String // Обратите внимание на названия полей!
) : Parcelable {
    constructor(parcel: Parcel) : this(
        parcel.readInt(),
        parcel.readInt(),
        parcel.readInt(),
        parcel.readString() ?: "",
        parcel.readString() ?: "",
        parcel.readString() ?: "",
        parcel.readString() ?: "",
        parcel.readString() ?: "",
        parcel.readString() ?: "" // Дополнительное поле
    )

    override fun writeToParcel(parcel: Parcel, flags: Int) {
        parcel.writeInt(ID_Stage)
        parcel.writeInt(ID_Project)
        parcel.writeInt(ID_Work)
        parcel.writeString(Start_Date)
        parcel.writeString(End_Date)
        parcel.writeString(Responsible_Stage)
        parcel.writeString(Position)
        parcel.writeString(Status)
        parcel.writeString(Description) // Дополнительное поле
    }

    override fun describeContents(): Int {
        return 0
    }

    fun toJson(): String {
        return Gson().toJson(this)
    }

    companion object CREATOR : Parcelable.Creator<Stage> {
        override fun createFromParcel(parcel: Parcel): Stage {
            return Stage(parcel)
        }

        override fun newArray(size: Int): Array<Stage?> {
            return arrayOfNulls(size)
        }
    }
}
