package com.example.projectuts

import android.os.Bundle
import android.widget.ArrayAdapter
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.projectuts.databinding.ActivityDetailMahasiswaBinding

class DetailMahasiswa : AppCompatActivity() {
    private lateinit var binding: ActivityDetailMahasiswaBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityDetailMahasiswaBinding.inflate(layoutInflater)
        setContentView(binding.root)

        //ambil data sementara
        val name = intent.getStringExtra("name")
        val nrp = intent.getStringExtra("nrp")
        val photo = intent.getIntExtra("photo", 0)
        val about = intent.getStringExtra("about")

        val items = arrayOf("About Me", "My Course", "My Experiences")
        val adapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, items)
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        binding.spinner.adapter = adapter

        binding.txtNama.text = name
        binding.txtNrp.text = nrp
        binding.imgMahasiswa.setImageResource(photo)
    }
}