package com.example.firebasepractice.model

import com.google.firebase.firestore.DocumentId

data class User(
    @DocumentId
    val id: String = "",
    val user: String = "" // Coincide con el campo 'user' de tu captura
)
