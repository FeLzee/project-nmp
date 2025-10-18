package com.example.projectuts

import android.os.Bundle
import android.view.View
import android.widget.AdapterView
import android.widget.ArrayAdapter
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.projectuts.databinding.ActivityDetailMahasiswaBinding

class DetailMahasiswa : AppCompatActivity() {
    private lateinit var binding: ActivityDetailMahasiswaBinding

    companion object{
        var totalFriend = 0
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityDetailMahasiswaBinding.inflate(layoutInflater)
        setContentView(binding.root)

        //ambil data sementara
        val name = intent.getStringExtra("name")
        val nrp = intent.getStringExtra("nrp")
        val photo = intent.getIntExtra("photo", 0)
        val program = intent.getStringExtra("program")
        val about = intent.getStringExtra("about")
        val experience = intent.getStringExtra("experience")
        val courses = intent.getStringExtra("courses")

        val items = arrayOf("About Me", "My Experience", "My Courses")
        val adapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, items)
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        binding.spinner.adapter = adapter

        binding.txtNama.text = name
        binding.txtNrp.text = nrp
        binding.imgMahasiswa.setImageResource(photo)
        binding.txtInfo.text = about
        binding.txtJumlahTeman.text = totalFriend.toString()

        // buat no 3
        if(program == "DSAI"){
            binding.radioDSAI.isChecked = true
        }
        else if (program == "IMES"){
            binding.radioIMES.isChecked = true
        }
        else if (program == "NCS"){
            binding.radioNCS.isChecked = true
        }
        else if (program == "GD"){
            binding.radioGD.isChecked = true
        }
        else if (program == "DMT"){
            binding.radioDMT.isChecked = true
        }
        else if (program == "SIB"){
            binding.radioSIB.isChecked = true
        }

        //menonaktifkan radio button ketika run app. bertujuan agar tidak bisa diganti ganti, radio button sesuai data
        for (i in 0 until binding.radioProgram.childCount){
            binding.radioProgram.getChildAt(i).isEnabled = false
        }
        // buat no 2
        binding.spinner.onItemSelectedListener =
            object:AdapterView.OnItemSelectedListener{
                override fun onItemSelected(
                    parent: AdapterView<*>?,
                    view: View?,
                    position: Int,
                    id: Long
                ) {
                    when (position) {
                        0 -> binding.txtInfo.text = about
                        1 -> binding.txtInfo.text = experience
                        2 -> binding.txtInfo.text = courses
                    }
                }
                override fun onNothingSelected(parent: AdapterView<*>?) {}
            }

        //buat no 5 dan 6
        binding.buttonRequestFriend.setOnClickListener {
            totalFriend++
            binding.txtJumlahTeman.text = totalFriend.toString()

            val dialog = AlertDialog.Builder(this)
            dialog.setMessage("Sukses tambah $name sebagai friend.\nFriend anda sekarang adalah $totalFriend.")
            dialog.setPositiveButton("OK") { d, _ -> d.dismiss() }
            dialog.show()
        }
    }
}