package com.example.whatsapp_xml_two

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import android.widget.ImageView
import androidx.recyclerview.widget.RecyclerView

class ChatAdapter(private val chatList: List<ChatItem>) :
    RecyclerView.Adapter<ChatAdapter.ChatViewHolder>() {

    class ChatViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val nameText: TextView = itemView.findViewById(R.id.nameText)
        val messagePreview: TextView = itemView.findViewById(R.id.messagePreview)
        val timeText: TextView = itemView.findViewById(R.id.timeText)
        val profileIcon: ImageView = itemView.findViewById(R.id.profileIcon)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ChatViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_chat, parent, false)
        return ChatViewHolder(view)
    }

    override fun onBindViewHolder(holder: ChatViewHolder, position: Int) {
        val chat = chatList[position]
        holder.nameText.text = chat.name
        holder.messagePreview.text = "Last message preview..."
        holder.timeText.text = chat.time
    }

    override fun getItemCount(): Int = chatList.size
}
