package com.example.gmail

import android.graphics.Color
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class EmailAdapter(
    private val emails: List<Email>
) : RecyclerView.Adapter<EmailAdapter.EmailViewHolder>() {

    inner class EmailViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val avatar: TextView = itemView.findViewById(R.id.tvAvatar)
        val sender: TextView = itemView.findViewById(R.id.tvSender)
        val subject: TextView = itemView.findViewById(R.id.tvSubject)
        val preview: TextView = itemView.findViewById(R.id.tvPreview)
        val time: TextView = itemView.findViewById(R.id.tvTime)
        val star: ImageView = itemView.findViewById(R.id.ivStar)
        val avatarContainer: View = itemView.findViewById(R.id.avatarContainer)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): EmailViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_email, parent, false)
        return EmailViewHolder(view)
    }

    override fun onBindViewHolder(holder: EmailViewHolder, position: Int) {
        val email = emails[position]

        // Chữ cái đầu
        val initial = email.sender.firstOrNull()?.uppercase() ?: "?"
        holder.avatar.text = initial

        // Tint màu shape tròn
        val bg = holder.avatarContainer.background.mutate()
        bg.setTint(Color.parseColor(email.avatarColor))

        holder.sender.text = email.sender
        holder.subject.text = email.subject
        holder.preview.text = email.preview
        holder.time.text = email.time
    }


    override fun getItemCount(): Int = emails.size
}