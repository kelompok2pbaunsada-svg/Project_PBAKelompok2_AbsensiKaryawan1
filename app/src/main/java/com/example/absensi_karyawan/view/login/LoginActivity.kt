package com.example.absensi_karyawan.view.login

import android.Manifest
import android.content.Intent
import android.content.pm.PackageManager
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.core.app.ActivityCompat
import com.example.absensi_karyawan.R
import com.example.absensi_karyawan.utils.SessionLogin
import com.example.absensi_karyawan.view.main.MainActivity
import com.google.android.material.button.MaterialButton
import com.google.android.material.textfield.TextInputEditText

class LoginActivity : AppCompatActivity() {

    private lateinit var session: SessionLogin
    private lateinit var inputNama: TextInputEditText
    private lateinit var inputPassword: TextInputEditText
    private lateinit var btnLogin: MaterialButton

    private val REQ_PERMISSION = 101

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)

        // Binding komponen
        inputNama = findViewById(R.id.inputNama)
        inputPassword = findViewById(R.id.inputPassword)
        btnLogin = findViewById(R.id.btnLogin)

        // Session
        session = SessionLogin(this)

        // Jika sudah login → langsung ke MainActivity
        if (session.isLoggedIn()) {
            startActivity(Intent(this, MainActivity::class.java))
            finish()
        }

        setPermission()

        btnLogin.setOnClickListener {
            val nama = inputNama.text.toString()
            val password = inputPassword.text.toString()

            if (nama.isEmpty() || password.isEmpty()) {
                Toast.makeText(this, "Form tidak boleh kosong!", Toast.LENGTH_SHORT).show()
            } else {
                session.createLoginSession(nama)
                startActivity(Intent(this, MainActivity::class.java))
                finish()
            }
        }
    }

    private fun setPermission() {
        if (ActivityCompat.checkSelfPermission(this, Manifest.permission.ACCESS_FINE_LOCATION)
            != PackageManager.PERMISSION_GRANTED
        ) {
            ActivityCompat.requestPermissions(
                this,
                arrayOf(Manifest.permission.ACCESS_FINE_LOCATION),
                REQ_PERMISSION
            )
        }
    }
}
