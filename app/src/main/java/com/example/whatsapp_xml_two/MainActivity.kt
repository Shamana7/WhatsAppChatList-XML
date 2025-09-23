package com.example.whatsapp_xml_two

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.DividerItemDecoration
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
class MainActivity : AppCompatActivity() {

    private val chatList = listOf(
        ChatItem("Amaresh Patil", "08:45 AM"),
        ChatItem("Kathiravan", "Yesterday"),
        ChatItem("Bhaskar Gupta", "Mon"),
        ChatItem("Aditya Agrawal", "Sun"),
        ChatItem("Shamana Shetty", "Sun"),
        ChatItem("prajwal patil", "Sun"),
        ChatItem("Mumma", "Sat"),
        ChatItem("Sawbhagya aunty", "Sat"),
        ChatItem("Anil kumar", "Sat"),
        ChatItem("Kirthana 2", "Sat"),
        ChatItem("Riha roy", "Sat"),
        ChatItem("Ajji", "Fri"),
        ChatItem("Family group", "Fri"),
        ChatItem("Roohi Shetty", "Fri"),
        ChatItem("Hemanth sir", "Fri")
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val recyclerView: RecyclerView = findViewById(R.id.recyclerView)
        recyclerView.layoutManager = LinearLayoutManager(this)
        recyclerView.adapter = ChatAdapter(chatList)
        recyclerView.addItemDecoration(DividerItemDecoration(this, DividerItemDecoration.VERTICAL))
    }
}

data class ChatItem(val name: String, val time: String)

