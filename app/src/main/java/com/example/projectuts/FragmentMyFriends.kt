package com.example.projectuts

import android.os.Bundle
import android.util.Log
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.LinearLayoutManager
import com.android.volley.Request
import com.android.volley.toolbox.StringRequest
import com.android.volley.toolbox.Volley
import com.example.projectuts.databinding.FragmentMahasiswaBinding
import com.example.projectuts.databinding.FragmentMyFriendsBinding
import org.json.JSONObject

class FragmentMyFriends : Fragment() {
    private lateinit var binding: FragmentMyFriendsBinding
    private lateinit var adapter: FriendsAdapter
    private val friends = ArrayList<Friends>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
    }

    override fun onResume() {
        super.onResume()
        loadFriends()
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        binding = FragmentMyFriendsBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        adapter = FriendsAdapter(friends)
        binding.listFriends.layoutManager = LinearLayoutManager(requireContext())
        binding.listFriends.adapter = adapter

        loadFriends()
    }
    private fun loadFriends(){
        val queue = Volley.newRequestQueue(requireContext())
        val url = "http://192.168.1.2/uas_nmp/get_friends.php"

        val request = StringRequest(
            Request.Method.GET, url,
            { response ->
                friends.clear()
                val obj = JSONObject(response)

                if (obj.getString("result") == "SUCCESS") {
                    val data = obj.getJSONArray("data")
                    for (i in 0 until data.length()) {
                        val s = data.getJSONObject(i)
                        friends.add(
                            Friends(
                                name = s.getString("name"),
                                nrp = s.getString("nrp"),
                                email = s.getString("email"),
                                program = s.getString("program"),
                                photo_url = s.getString("photo_url")
                            )
                        )
                    }
                }
                adapter.notifyDataSetChanged()
            },
            { error ->
                Log.e("api", error.toString())
            }
        )
        queue.add(request)
    }

}