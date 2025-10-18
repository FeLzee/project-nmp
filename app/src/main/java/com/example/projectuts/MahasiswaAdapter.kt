package com.example.projectuts

import android.content.Intent
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.projectuts.databinding.DataCardBinding

class MahasiswaAdapter() : RecyclerView.Adapter<MahasiswaAdapter.DataViewHolder>(){
    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): DataViewHolder {
        val binding = DataCardBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return DataViewHolder(binding)
    }

    override fun onBindViewHolder(
        holder: DataViewHolder,
        position: Int
    ) {
        //variabel global biar ga repot
        val mahasiswa = MahasiswaData.mahasiswa[position]

        holder.binding.txtNama.text = mahasiswa.name
        holder.binding.nrpMahasiswa.text = mahasiswa.nrp
        holder.binding.prodiMahasiswa.text = mahasiswa.program
        holder.binding.imgMahasiswa.setImageResource(mahasiswa.photo)

        //waktu card diclick pindah halaman
        holder.itemView.setOnClickListener {
            val context = holder.itemView.context
            val intent = Intent(context, DetailMahasiswa::class.java)

            intent.putExtra("name", mahasiswa.name)
            intent.putExtra("nrp", mahasiswa.nrp)
            intent.putExtra("program", mahasiswa.program)
            intent.putExtra("photo", mahasiswa.photo)
            intent.putExtra("about", mahasiswa.about)
            intent.putExtra("experience", mahasiswa.experience)
            intent.putExtra("courses", mahasiswa.courses)

            context.startActivity(intent)
        }
    }

    override fun getItemCount(): Int {
        return MahasiswaData.mahasiswa.size
    }


    class DataViewHolder(val binding: DataCardBinding):
        RecyclerView.ViewHolder(binding.root)
}
