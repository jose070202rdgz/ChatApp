package com.example.chatapp

data class Message(
    val id: String = "",
    val text: String = "",
    val sender: String = "",
    val timestamp: Long = 0L
)