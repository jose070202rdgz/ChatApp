package com.example.chatapp

import android.app.AlertDialog
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.firebase.database.*
import com.example.chatapp.R

class MainActivity : AppCompatActivity() {

    private lateinit var database: DatabaseReference
    private lateinit var adapter: MessageAdapter
    private lateinit var currentUser: String
    private val messageList = mutableListOf<Message>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        elegirUsuario()
    }

    private fun elegirUsuario() {
        val opciones = arrayOf("Usuario 1", "Usuario 2")
        AlertDialog.Builder(this)
            .setTitle("¿Quién eres?")
            .setItems(opciones) { _, which ->
                currentUser = opciones[which]
                iniciarChat()
            }
            .setCancelable(false)
            .show()
    }

    private fun iniciarChat() {
        val tvUserName = findViewById<TextView>(R.id.tvUserName)
        val recyclerView = findViewById<RecyclerView>(R.id.recyclerView)
        val etMessage = findViewById<EditText>(R.id.etMessage)
        val btnSend = findViewById<Button>(R.id.btnSend)

        tvUserName.text = "Conectado como: $currentUser"

        adapter = MessageAdapter(messageList, currentUser)
        val layoutManager = LinearLayoutManager(this)
        layoutManager.stackFromEnd = true
        recyclerView.layoutManager = layoutManager
        recyclerView.adapter = adapter

        database = FirebaseDatabase.getInstance().getReference("messages")

        database.addChildEventListener(object : ChildEventListener {
            override fun onChildAdded(snapshot: DataSnapshot, previousChildName: String?) {
                val message = snapshot.getValue(Message::class.java)
                if (message != null) {
                    adapter.addMessage(message)
                    recyclerView.scrollToPosition(messageList.size - 1)
                }
            }
            override fun onChildChanged(snapshot: DataSnapshot, previousChildName: String?) {}
            override fun onChildRemoved(snapshot: DataSnapshot) {}
            override fun onChildMoved(snapshot: DataSnapshot, previousChildName: String?) {}
            override fun onCancelled(error: DatabaseError) {}
        })

        btnSend.setOnClickListener {
            val texto = etMessage.text.toString().trim()
            if (texto.isNotEmpty()) {
                val id = database.push().key ?: return@setOnClickListener
                val mensaje = Message(
                    id = id,
                    text = texto,
                    sender = currentUser,
                    timestamp = System.currentTimeMillis()
                )
                database.child(id).setValue(mensaje)
                etMessage.setText("")
            }
        }
    }
}
