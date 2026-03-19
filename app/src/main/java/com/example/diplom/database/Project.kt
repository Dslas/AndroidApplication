package com.example.diplom.database

import android.os.Parcel
import android.os.Parcelable
import com.google.gson.Gson
import com.google.gson.annotations.SerializedName

data class Project(
    @SerializedName("iD_Project") var ID_Project: Int,
    @SerializedName("name") var Name: String,
    @SerializedName("location") var Location: String,
    @SerializedName("coordinates") var Coordinates: String,
    @SerializedName("responsible") var Responsible: String,
    @SerializedName("position") var Position: String,
    @SerializedName("status") var Status: String
) : Parcelable {
    constructor(parcel: Parcel) : this(
        parcel.readInt(),
        parcel.readString() ?: "",
        parcel.readString() ?: "",
        parcel.readString() ?: "",
        parcel.readString() ?: "",
        parcel.readString() ?: "",
        parcel.readString() ?: ""
    )

    override fun writeToParcel(parcel: Parcel, flags: Int) {
        parcel.writeInt(ID_Project)
        parcel.writeString(Name)
        parcel.writeString(Location)
        parcel.writeString(Coordinates)
        parcel.writeString(Responsible)
        parcel.writeString(Position)
        parcel.writeString(Status)
    }

    override fun describeContents(): Int {
        return 0
    }

    // Метод для преобразования объекта в JSON-формат
    fun toJson(): String {
        return Gson().toJson(this)
    }

    companion object CREATOR : Parcelable.Creator<Project> {
        override fun createFromParcel(parcel: Parcel): Project {
            return Project(parcel)
        }

        override fun newArray(size: Int): Array<Project?> {
            return arrayOfNulls(size)
        }
    }
}
