package com.example.absensi_karyawan.view.absen

import android.Manifest
import android.content.Intent
import android.content.pm.PackageManager
import android.graphics.BitmapFactory
import android.location.Geocoder
import android.os.Bundle
import android.provider.MediaStore
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.core.app.ActivityCompat
import androidx.core.content.FileProvider
import androidx.lifecycle.ViewModelProvider
import com.example.absensi_karyawan.BuildConfig
import com.example.absensi_karyawan.databinding.ActivityAbsenBinding
import com.example.absensi_karyawan.utils.BitmapManager
import com.example.absensi_karyawan.utils.SessionLogin
import com.example.absensi_karyawan.viewmodel.AbsenViewModel
import com.google.android.gms.location.LocationServices
import java.io.File
import java.text.SimpleDateFormat
import java.util.*

class AbsenActivity : AppCompatActivity() {

    companion object {
        const val DATA_TITLE = "DATA_TITLE"
        const val REQ_CAMERA = 101
        const val REQ_LOCATION = 102
    }

    private lateinit var binding: ActivityAbsenBinding
    private lateinit var imageFile: File
    private var base64Image = ""
    private lateinit var absenViewModel: AbsenViewModel

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityAbsenBinding.inflate(layoutInflater)
        setContentView(binding.root)

        absenViewModel = ViewModelProvider(this)[AbsenViewModel::class.java]

        val status = intent.getStringExtra(DATA_TITLE) ?: "MASUK"
        binding.tvTitle.text = "Absen $status"
        binding.btnAbsen.text = status

        val session = SessionLogin(this)
        binding.inputNama.setText(session.pref.getString(SessionLogin.KEY_NAMA, ""))

        val sdf = SimpleDateFormat("dd MMMM yyyy HH:mm", Locale.getDefault())
        binding.inputTanggal.setText(sdf.format(Date()))

        binding.toolbar.setNavigationOnClickListener { finish() }

        binding.btnTakePhoto.setOnClickListener { openCamera() }
        binding.btnAbsen.setOnClickListener { saveAbsen(status) }

        // 🔥 Ambil lokasi otomatis
        getCurrentLocation()
    }

    // ================= CAMERA =================
    private fun openCamera() {
        val intent = Intent(MediaStore.ACTION_IMAGE_CAPTURE)
        imageFile = File.createTempFile("IMG_", ".jpg", cacheDir)
        val uri = FileProvider.getUriForFile(this, BuildConfig.APPLICATION_ID + ".provider", imageFile)
        intent.putExtra(MediaStore.EXTRA_OUTPUT, uri)
        startActivityForResult(intent, REQ_CAMERA)
    }

    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)
        if (requestCode == REQ_CAMERA && resultCode == RESULT_OK) {
            val bitmap = BitmapFactory.decodeFile(imageFile.absolutePath)
            binding.imageSelfie.setImageBitmap(bitmap)
            base64Image = BitmapManager.bitmapToBase64(bitmap)
        }
    }

    // ================= GPS =================
    private fun getCurrentLocation() {
        if (ActivityCompat.checkSelfPermission(this, Manifest.permission.ACCESS_FINE_LOCATION)
            != PackageManager.PERMISSION_GRANTED
        ) {
            ActivityCompat.requestPermissions(
                this,
                arrayOf(Manifest.permission.ACCESS_FINE_LOCATION),
                REQ_LOCATION
            )
            return
        }

        val fused = LocationServices.getFusedLocationProviderClient(this)

        fused.getCurrentLocation(
            com.google.android.gms.location.Priority.PRIORITY_HIGH_ACCURACY,
            null
        ).addOnSuccessListener { location ->
            if (location != null) {
                val geocoder = Geocoder(this, Locale.getDefault())
                val list = geocoder.getFromLocation(location.latitude, location.longitude, 1)
                if (!list.isNullOrEmpty()) {
                    val alamat = list[0].getAddressLine(0)
                    binding.inputLokasi.setText(alamat)
                }
            }
        }
    }

    override fun onRequestPermissionsResult(
        requestCode: Int,
        permissions: Array<out String>,
        grantResults: IntArray
    ) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults)
        if (requestCode == REQ_LOCATION && grantResults.isNotEmpty()
            && grantResults[0] == PackageManager.PERMISSION_GRANTED
        ) {
            getCurrentLocation()
        }
    }

    // ================= SAVE =================
    private fun saveAbsen(status: String) {
        val nama = binding.inputNama.text.toString()
        val tanggal = binding.inputTanggal.text.toString()
        val lokasi = binding.inputLokasi.text.toString()
        val ket = binding.inputKeterangan.text.toString()

        if (nama.isEmpty() || tanggal.isEmpty() || lokasi.isEmpty() || base64Image.isEmpty()) {
            Toast.makeText(this, "Semua data wajib diisi!", Toast.LENGTH_SHORT).show()
            return
        }

        absenViewModel.addDataAbsen(
            status,
            base64Image,
            nama,
            tanggal,
            lokasi,
            ket
        )

        Toast.makeText(this, "Absen $status berhasil", Toast.LENGTH_SHORT).show()
        finish()
    }
}
