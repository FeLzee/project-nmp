package com.example.projectuts

import android.content.Intent
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.projectuts.databinding.DataCardBinding
import com.squareup.picasso.Picasso

class MahasiswaAdapter(
    private val students: ArrayList<Mahasiswa>
) : RecyclerView.Adapter<MahasiswaAdapter.DataViewHolder>() {

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): DataViewHolder {
        val binding = DataCardBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return DataViewHolder(binding)
    }

    override fun onBindViewHolder(holder: DataViewHolder, position: Int) {
        val mahasiswa = students[position]

        holder.binding.txtNama.text = mahasiswa.name
        holder.binding.nrpMahasiswa.text = mahasiswa.nrp
        holder.binding.prodiMahasiswa.text = mahasiswa.program

        //load image dari URL
        Picasso.get().load(mahasiswa.photo_url).into(holder.binding.imgMahasiswa)

        holder.itemView.setOnClickListener {
            val context = holder.itemView.context
            val intent = Intent(context, DetailMahasiswa::class.java)

            intent.putExtra("nrp", mahasiswa.nrp)
            context.startActivity(intent)
        }
    }

    override fun getItemCount(): Int = students.size

    class DataViewHolder(val binding: DataCardBinding) :
        RecyclerView.ViewHolder(binding.root)
}
