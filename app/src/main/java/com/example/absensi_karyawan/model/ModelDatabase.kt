package com.example.absensi_karyawan.model

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey
import com.google.android.gms.common.api.Status
import java.io.Serializable

@Entity(tableName = "tbl_absensi")
data class ModelDatabase(

    @PrimaryKey(autoGenerate = true)
    @ColumnInfo(name = "uid")
    val uid: Int = 0,

    @ColumnInfo(name = "nama")
    val nama: String,

    @ColumnInfo(name = "status")
    val status: String,

    @ColumnInfo(name = "foto_selfie")
    val fotoSelfie: String,

    @ColumnInfo(name = "tanggal")
    val tanggal: String,

    @ColumnInfo(name = "lokasi")
    val lokasi: String,

    @ColumnInfo(name = "keterangan")
    val keterangan: String

) : Serializable
