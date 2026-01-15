package com.example.absensi_karyawan.view.history

import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.absensi_karyawan.adapter.HistoryAdapter
import com.example.absensi_karyawan.database.DatabaseClient
import com.example.absensi_karyawan.databinding.ActivityHistoryBinding
import com.example.absensi_karyawan.model.ModelDatabase
import kotlin.concurrent.thread

class HistoryActivity : AppCompatActivity(),
    HistoryAdapter.HistoryAdapterCallback {

    private lateinit var binding: ActivityHistoryBinding
    private lateinit var historyAdapter: HistoryAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityHistoryBinding.inflate(layoutInflater)
        setContentView(binding.root)

        historyAdapter = HistoryAdapter(this, mutableListOf(), this)
        binding.rvHistory.layoutManager = LinearLayoutManager(this)
        binding.rvHistory.adapter = historyAdapter

        loadData()

        binding.toolbar.setNavigationOnClickListener { finish() }
    }

    private fun loadData() {
        DatabaseClient.getInstance(this)
            .appDatabase
            .databaseDao()
            .getAllHistory()
            .observe(this) { list ->
                if (list.isNotEmpty()) {
                    binding.tvNotFound.visibility = View.GONE
                    binding.rvHistory.visibility = View.VISIBLE
                    historyAdapter.setDataAdapter(list)
                } else {
                    binding.tvNotFound.visibility = View.VISIBLE
                    binding.rvHistory.visibility = View.GONE
                }
            }
    }

    override fun onDelete(modelDatabase: ModelDatabase) {
        thread {
            DatabaseClient.getInstance(this)
                .appDatabase
                .databaseDao()
                .deleteHistoryById(modelDatabase.uid)

            runOnUiThread {
                Toast.makeText(this, "Data dihapus", Toast.LENGTH_SHORT).show()
            }
        }
    }

    override fun onItemClick(modelDatabase: ModelDatabase) {
        Toast.makeText(this, "Klik: ${modelDatabase.nama}", Toast.LENGTH_SHORT).show()
    }
}
