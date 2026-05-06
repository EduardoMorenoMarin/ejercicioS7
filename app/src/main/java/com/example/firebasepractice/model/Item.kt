package com.example.firebasepractice.model

import com.google.firebase.firestore.DocumentId

data class Item(
    @DocumentId
    val id: String = "",
    val name: String = "",
    val description: String = ""
)
