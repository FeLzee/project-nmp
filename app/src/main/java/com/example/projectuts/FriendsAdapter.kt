package com.example.projectuts

import android.content.Intent
import android.net.Uri
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.projectuts.databinding.ItemFriendsBinding
import com.squareup.picasso.Picasso

class FriendsAdapter(
    private val friends: ArrayList<Friends>
) : RecyclerView.Adapter<FriendsAdapter.ViewHolder>() {

    inner class ViewHolder(val binding: ItemFriendsBinding) :
        RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemFriendsBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val m = friends[position]

        holder.binding.txtNama.text = m.name
        holder.binding.txtNrp.text = m.nrp
        holder.binding.txtProgram.text = m.program
        Picasso.get().load(m.photo_url).into(holder.binding.imgMahasiswa)

        holder.itemView.setOnClickListener(null)

        holder.binding.btnEmail.setOnClickListener {
            val intent = Intent(Intent.ACTION_SENDTO)
            intent.data = Uri.parse("mailto:${m.email}")

            intent.putExtra(Intent.EXTRA_SUBJECT, "Hello ${m.name}")
            holder.itemView.context.startActivity(intent)
        }
    }

    override fun getItemCount(): Int = friends.size
}
