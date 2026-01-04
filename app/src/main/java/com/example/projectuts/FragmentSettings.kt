package com.example.projectuts

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatDelegate
import com.android.volley.Request
import com.android.volley.toolbox.StringRequest
import com.android.volley.toolbox.Volley
import com.example.projectuts.databinding.FragmentSettingsBinding
import org.json.JSONObject

class FragmentSettings : Fragment() {
    private lateinit var binding: FragmentSettingsBinding

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentSettingsBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        /* NIGHT MODE */
        binding.switchNight.setOnCheckedChangeListener { _, isChecked ->
            if (isChecked) {
                AppCompatDelegate.setDefaultNightMode(
                    AppCompatDelegate.MODE_NIGHT_YES
                )
            } else {
                AppCompatDelegate.setDefaultNightMode(
                    AppCompatDelegate.MODE_NIGHT_NO
                )
            }
        }

        /* RESET FRIENDS */
        binding.btnResetFriends.setOnClickListener {
            resetFriends()
        }
    }

    private fun resetFriends() {
        val url = "http://192.168.1.2/uas_nmp/reset_friends.php"
        val request = StringRequest(
            Request.Method.GET,
            url,
            { response ->
                val obj = JSONObject(response)
                if (obj.getString("result") == "SUCCESS") {
                    AlertDialog.Builder(requireContext())
                        .setMessage("Semua friends berhasil di-reset.")
                        .setPositiveButton("OK", null)
                        .show()
                }
            },
            { }
        )
        Volley.newRequestQueue(requireContext()).add(request)
    }

}