package com.example.absensi_karyawan.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import com.example.absensi_karyawan.database.DatabaseClient
import com.example.absensi_karyawan.database.dao.DatabaseDao
import com.example.absensi_karyawan.model.ModelDatabase
import io.reactivex.Completable
import io.reactivex.android.schedulers.AndroidSchedulers
import io.reactivex.schedulers.Schedulers

class AbsenViewModel(application: Application) : AndroidViewModel(application) {

    private val databaseDao: DatabaseDao =
        DatabaseClient.getInstance(application).appDatabase.databaseDao()

    fun addDataAbsen(
        status: String,
        foto: String,
        nama: String,
        tanggal: String,
        lokasi: String,
        keterangan: String
    ) {
        Completable.fromAction {
            val data = ModelDatabase(
                uid = 0,
                nama = nama,
                status = status,
                fotoSelfie = foto,
                tanggal = tanggal,
                lokasi = lokasi,
                keterangan = keterangan
            )
            databaseDao.insertData(data)
        }
            .subscribeOn(Schedulers.io())
            .observeOn(AndroidSchedulers.mainThread())
            .subscribe()
    }
}
