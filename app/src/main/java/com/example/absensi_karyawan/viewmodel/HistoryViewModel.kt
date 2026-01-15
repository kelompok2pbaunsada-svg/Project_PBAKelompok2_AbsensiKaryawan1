package com.example.absensi_karyawan.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import com.example.absensi_karyawan.database.DatabaseClient
import com.example.absensi_karyawan.database.dao.DatabaseDao
import com.example.absensi_karyawan.model.ModelDatabase
import io.reactivex.Completable
import io.reactivex.android.schedulers.AndroidSchedulers
import io.reactivex.schedulers.Schedulers

class HistoryViewModel(application: Application) : AndroidViewModel(application) {

    private val databaseDao: DatabaseDao =
        DatabaseClient.getInstance(application).appDatabase.databaseDao()

    val dataLaporan: LiveData<List<ModelDatabase>> = databaseDao.getAllHistory()

    fun deleteDataById(uid: Int) {
        Completable.fromAction {
            databaseDao.deleteHistoryById(uid)
        }
            .subscribeOn(Schedulers.io())
            .observeOn(AndroidSchedulers.mainThread())
            .subscribe()
    }

    fun deleteAll() {
        Completable.fromAction {
            databaseDao.deleteAllHistory()
        }
            .subscribeOn(Schedulers.io())
            .observeOn(AndroidSchedulers.mainThread())
            .subscribe()
    }
}
