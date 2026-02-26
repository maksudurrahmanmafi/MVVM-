package com.example.studentmanagement

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "profile")
data class Profile(
    @PrimaryKey(autoGenerate = true)
    val id:Int = 0,
    val image:Int = 0,
    val name:String,
    val department:String,
    val phone : String,
    val email:String,
    val address:String
)
