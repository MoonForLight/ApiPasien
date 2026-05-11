package com.example.apipasien.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.apipasien.databinding.ItemPasienBinding
import com.example.apipasien.model.Pasien

class PasienAdapter(
    private val listPasien: List<Pasien>
) : RecyclerView.Adapter<PasienAdapter.ViewHolder>() {

    inner class ViewHolder(
        val binding: ItemPasienBinding
    ) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): ViewHolder {

        val binding = ItemPasienBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )

        return ViewHolder(binding)
    }

    override fun getItemCount(): Int {
        return listPasien.size
    }

    override fun onBindViewHolder(
        holder: ViewHolder,
        position: Int
    ) {

        val pasien = listPasien[position]

        holder.binding.tvNama.text = pasien.nama

        holder.binding.tvTanggal.text =
            "Tanggal Lahir : ${pasien.tanggal_lahir}"

        holder.binding.tvKelamin.text =
            "Jenis Kelamin : ${pasien.jenis_kelamin}"

        holder.binding.tvAlamat.text =
            "Alamat : ${pasien.alamat}"

        holder.binding.tvTelepon.text =
            "No Telepon : ${pasien.no_telepon}"
    }
}