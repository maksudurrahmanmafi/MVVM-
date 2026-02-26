package com.example.studentmanagement

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
@Database(entities = [Profile::class], version = 1)
abstract class ProfileDatabase:RoomDatabase() {
    abstract fun profileDao():ProfileDao
    companion object{
        private var database:ProfileDatabase?=null
        fun getdata(context: Context):ProfileDatabase{
            if(database==null){
                database = Room.databaseBuilder(
                    context.applicationContext,
                    ProfileDatabase::class.java,
                    "profile_db"
                ).allowMainThreadQueries().build()
            }
            return database!!
        }
    }
}