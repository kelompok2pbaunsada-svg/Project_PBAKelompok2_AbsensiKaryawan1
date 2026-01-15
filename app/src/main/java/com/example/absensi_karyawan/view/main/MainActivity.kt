package com.example.absensi_karyawan.view.main

import android.content.Intent
import android.os.Bundle
import android.view.View
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import com.example.absensi_karyawan.R
import com.example.absensi_karyawan.utils.SessionLogin
import com.example.absensi_karyawan.view.absen.AbsenActivity
import com.example.absensi_karyawan.view.history.HistoryActivity

class MainActivity : AppCompatActivity() {

    private lateinit var strTitle: String
    private lateinit var session: SessionLogin

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)          // <== INI WAJIB
        setContentView(R.layout.activity_main)     // <== INI WAJIB

        setInitLayout()
    }

    private fun setInitLayout() {
        session = SessionLogin(this)
        session.checkLogin()

        findViewById<View>(R.id.cvAbsenMasuk).setOnClickListener {
            strTitle = "MASUK"
            val intent = Intent(this, AbsenActivity::class.java)
            intent.putExtra(AbsenActivity.DATA_TITLE, strTitle)
            startActivity(intent)
        }

        findViewById<View>(R.id.cvAbsenKeluar).setOnClickListener {
            strTitle = "KELUAR"
            val intent = Intent(this, AbsenActivity::class.java)
            intent.putExtra(AbsenActivity.DATA_TITLE, strTitle)
            startActivity(intent)
        }

        findViewById<View>(R.id.cvPerizinan).setOnClickListener {
            strTitle = "IZIN"
            val intent = Intent(this, AbsenActivity::class.java)
            intent.putExtra(AbsenActivity.DATA_TITLE, strTitle)
            startActivity(intent)
        }

        findViewById<View>(R.id.cvHistory).setOnClickListener {
            startActivity(Intent(this, HistoryActivity::class.java))
        }

        findViewById<View>(R.id.imageLogout).setOnClickListener {
            AlertDialog.Builder(this)
                .setMessage("Yakin Anda ingin Logout?")
                .setPositiveButton("Ya") { _, _ ->
                    session.logoutUser()
                    finishAffinity()
                }
                .setNegativeButton("Batal", null)
                .show()
        }
    }
}
