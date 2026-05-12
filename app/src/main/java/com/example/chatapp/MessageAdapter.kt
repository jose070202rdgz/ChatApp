package com.example.chatapp

import android.graphics.Color
import android.view.Gravity
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.LinearLayout
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class MessageAdapter(
    private val messages: MutableList<Message>,
    private val currentUser: String
) : RecyclerView.Adapter<MessageAdapter.MessageViewHolder>() {

    inner class MessageViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val tvSender: TextView = view.findViewById(R.id.tvSender)
        val tvMessage: TextView = view.findViewById(R.id.tvMessage)
        val container: LinearLayout = view.findViewById(R.id.messageContainer)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MessageViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_message, parent, false)
        return MessageViewHolder(view)
    }

    override fun onBindViewHolder(holder: MessageViewHolder, position: Int) {
        val message = messages[position]
        holder.tvMessage.text = message.text

        if (message.sender == currentUser) {
            // Mensaje propio — derecha, azul
            holder.container.gravity = Gravity.END
            holder.tvSender.visibility = View.GONE
            holder.tvMessage.setBackgroundColor(Color.parseColor("#1976D2"))
            holder.tvMessage.setTextColor(Color.WHITE)
        } else {
            // Mensaje del otro — izquierda, gris
            holder.container.gravity = Gravity.START
            holder.tvSender.visibility = View.VISIBLE
            holder.tvSender.text = message.sender
            holder.tvMessage.setBackgroundColor(Color.parseColor("#E0E0E0"))
            holder.tvMessage.setTextColor(Color.BLACK)
        }
    }

    override fun getItemCount() = messages.size

    fun addMessage(message: Message) {
        messages.add(message)
        notifyItemInserted(messages.size - 1)
    }
}