package com.example.absensi_karyawan.database

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.absensi_karyawan.database.dao.DatabaseDao
import com.example.absensi_karyawan.model.ModelDatabase

@Database(entities = [ModelDatabase::class], version = 3, exportSchema = false)
abstract class AppDatabase : RoomDatabase() {
    abstract fun databaseDao(): DatabaseDao
}
