package com.example.absensi_karyawan.adapter

import android.content.Context
import android.content.res.ColorStateList
import android.graphics.Color
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.cardview.widget.CardView
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.bumptech.glide.load.engine.DiskCacheStrategy
import com.example.absensi_karyawan.R
import com.example.absensi_karyawan.model.ModelDatabase
import com.example.absensi_karyawan.utils.BitmapManager
import com.google.android.material.imageview.ShapeableImageView

class HistoryAdapter(
    private val mContext: Context,
    private val modelDatabase: MutableList<ModelDatabase>,
    private val mAdapterCallback: HistoryAdapterCallback
) : RecyclerView.Adapter<HistoryAdapter.ViewHolder>() {

    fun setDataAdapter(items: List<ModelDatabase>) {
        modelDatabase.clear()
        modelDatabase.addAll(items)
        notifyDataSetChanged()
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.list_history_absen, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val data = modelDatabase[position]

        holder.tvNomor.text = data.uid.toString()
        holder.tvNama.text = data.nama
        holder.tvLokasi.text = data.lokasi
        holder.tvAbsenTime.text = data.tanggal
        holder.tvStatusAbsen.text = data.status

        // ==== FOTO (ANTI CRASH) ====
        if (data.fotoSelfie.isNotEmpty()) {
            Glide.with(mContext)
                .load(BitmapManager.base64ToBitmap(data.fotoSelfie))
                .diskCacheStrategy(DiskCacheStrategy.ALL)
                .placeholder(R.drawable.ic_photo_camera)
                .into(holder.imageProfile)
        } else {
            holder.imageProfile.setImageResource(R.drawable.ic_photo_camera)
        }

        // ==== WARNA STATUS ====
        when (data.status) {
            "MASUK" -> holder.colorStatus.backgroundTintList =
                ColorStateList.valueOf(Color.GREEN)

            "KELUAR" -> holder.colorStatus.backgroundTintList =
                ColorStateList.valueOf(Color.RED)

            "IZIN" -> holder.colorStatus.backgroundTintList =
                ColorStateList.valueOf(Color.BLUE)

            else -> holder.colorStatus.backgroundTintList =
                ColorStateList.valueOf(Color.GRAY)
        }
    }

    override fun getItemCount(): Int = modelDatabase.size

    inner class ViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {

        val tvStatusAbsen: TextView = itemView.findViewById(R.id.tvStatusAbsen)
        val tvNomor: TextView = itemView.findViewById(R.id.tvNomor)
        val tvNama: TextView = itemView.findViewById(R.id.tvNama)
        val tvLokasi: TextView = itemView.findViewById(R.id.tvLokasi)
        val tvAbsenTime: TextView = itemView.findViewById(R.id.tvAbsenTime)
        val cvHistory: CardView = itemView.findViewById(R.id.cvHistory)
        val imageProfile: ShapeableImageView = itemView.findViewById(R.id.imageProfile)
        val colorStatus: View = itemView.findViewById(R.id.colorStatus)

        init {
            cvHistory.setOnClickListener {
                val pos = bindingAdapterPosition
                if (pos != RecyclerView.NO_POSITION) {
                    mAdapterCallback.onItemClick(modelDatabase[pos])
                }
            }

            cvHistory.setOnLongClickListener {
                val pos = bindingAdapterPosition
                if (pos != RecyclerView.NO_POSITION) {
                    mAdapterCallback.onDelete(modelDatabase[pos])
                }
                true
            }
        }
    }

    interface HistoryAdapterCallback {
        fun onItemClick(modelDatabase: ModelDatabase)
        fun onDelete(modelDatabase: ModelDatabase)
    }
}
