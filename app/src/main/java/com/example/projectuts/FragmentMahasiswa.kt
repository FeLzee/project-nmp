package com.example.projectuts

import android.os.Bundle
import android.util.Log
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.LinearLayoutManager
import com.android.volley.Request
import com.android.volley.Response
import com.android.volley.toolbox.StringRequest
import com.android.volley.toolbox.Volley
import com.example.projectuts.databinding.FragmentMahasiswaBinding
import org.json.JSONObject

class FragmentMahasiswa : Fragment() {

    private val student = ArrayList<Mahasiswa>()
    private lateinit var binding: FragmentMahasiswaBinding
    private lateinit var adapter:MahasiswaAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        binding = FragmentMahasiswaBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        adapter = MahasiswaAdapter(student)
        binding.listMahasiswa.layoutManager = LinearLayoutManager(requireContext())
        binding.listMahasiswa.adapter = adapter
        binding.listMahasiswa.setHasFixedSize(true)
    }

    override fun onResume() {
        super.onResume()
        loadStudents()
    }

    private fun loadStudents(){
        val q = Volley.newRequestQueue(activity)
        val url = "http://192.168.1.2/uas_nmp/get_all_student.php"
        val stringRequest = StringRequest(
            Request.Method.GET, url, {
                Log.d("apiresult", it)
                student.clear()

                val obj = JSONObject(it)
                if(obj.getString("result")=="SUCCESS"){
                    val data = obj.getJSONArray("data")
                    for (i in 0 until data.length()) {
                        val s = data.getJSONObject(i)
                        student.add(
                            Mahasiswa(
                                s.getString("name"),
                                s.getString("nrp"),
                                s.getString("program"),
                                s.getString("photo_url"),
                                s.getString("about_me"),
                                s.getString("my_experiences"),
                                s.getString("my_courses"),
                            )
                        )
                    }
                    adapter.notifyDataSetChanged()
                }
            },
            {
                Log.e("apiresult", it.message.toString())
            })
        q.add(stringRequest)
    }
}