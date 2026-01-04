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
import com.android.volley.Request
import com.android.volley.Response
import com.android.volley.toolbox.StringRequest
import com.android.volley.toolbox.Volley
import com.example.projectuts.databinding.ActivityDetailMahasiswaBinding
import com.squareup.picasso.Picasso
import org.json.JSONObject

class DetailMahasiswa : AppCompatActivity() {
    private lateinit var binding: ActivityDetailMahasiswaBinding
    private lateinit var name: String
    private lateinit var program: String
    private var about = ""
    private var experience = ""
    private var courses = ""

    companion object{
        var totalFriend = 0
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityDetailMahasiswaBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val nrp = intent.getStringExtra("nrp") ?: return

        loadStudent(nrp)

        //buat no 5 dan 6
        binding.buttonRequestFriend.setOnClickListener {
            addFriend(nrp)

        }
    }

    private fun addFriend(nrp: String){
        val url = "http://192.168.1.2/uas_nmp/insert_friends.php?nrp=$nrp"
        val req = StringRequest(Request.Method.GET, url, {
            val obj = JSONObject(it)
            val total = obj.getInt("total")

            binding.txtJumlahTeman.text = total.toString()
            binding.buttonRequestFriend.isEnabled = false

            AlertDialog.Builder(this)
                .setMessage("Sukses tambah $name sebagai friend.\nFriend anda sekarang adalah $total.")
                .setPositiveButton("OK", null)
                .show()
        }, {})
        Volley.newRequestQueue(this).add(req)
    }

    private fun setupSpinner(){
        val items = arrayOf("About Me", "My Experience", "My Courses")
        val adapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, items)
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        binding.spinner.adapter = adapter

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
    }

    private fun setupRadio(program: String){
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
    }

    private fun loadStudent(nrp: String){
        val q = Volley.newRequestQueue(this)
        val url = "http://192.168.1.2/uas_nmp/get_student_id.php?nrp=$nrp"

        val req = StringRequest(
            Request.Method.GET, url, {
                response ->
                val obj = JSONObject(response)
                if(obj.getString("result")=="SUCCESS"){
                    val s = obj.getJSONObject("data")

                    name = s.getString("name")
                    program = s.getString("program")
                    about = s.getString("about_me")
                    experience = s.getString("my_experiences")
                    courses = s.getString("my_courses")

                    setupSpinner()
                    binding.txtNama.text = name
                    binding.txtNrp.text = s.getString("nrp")
                    binding.txtJumlahTeman.text = totalFriend.toString()

                    Picasso.get()
                        .load(s.getString("photo_url"))
                        .into(binding.imgMahasiswa)
                    setupRadio(program)
                    disableRadio()
                    binding.txtInfo.text = about
                }
            },
            { error->
                error.printStackTrace()
            }
        )
        q.add(req)
    }

    private fun disableRadio() {
        for (i in 0 until binding.radioProgram.childCount) {
            binding.radioProgram.getChildAt(i).isEnabled = false
        }
    }
}