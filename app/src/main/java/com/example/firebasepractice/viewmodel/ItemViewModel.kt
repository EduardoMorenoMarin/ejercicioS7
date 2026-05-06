package com.example.firebasepractice.viewmodel

import android.util.Log
import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import com.example.firebasepractice.constants.Constants
import com.example.firebasepractice.model.Item
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.toObjects

class ItemViewModel : ViewModel() {
    private val db = FirebaseFirestore.getInstance()
    private val collection = db.collection(Constants.ITEMS_COLLECTION)

    private val _items = mutableStateOf<List<Item>>(emptyList())
    val items: State<List<Item>> = _items

    private val _errorMessage = mutableStateOf<String?>(null)
    val errorMessage: State<String?> = _errorMessage

    init {
        Log.d("ItemViewModel", "Iniciando con colección: ${Constants.ITEMS_COLLECTION}")
        getItems()
    }

    private fun getItems() {
        collection.addSnapshotListener { snapshot, error ->
            if (error != null) {
                Log.e("ItemViewModel", "Error al escuchar: ${error.message}")
                _errorMessage.value = "Error de conexión: ${error.message}"
                return@addSnapshotListener
            }
            if (snapshot != null) {
                try {
                    val list = snapshot.toObjects<Item>()
                    Log.d("ItemViewModel", "Items recibidos: ${list.size}")
                    _items.value = list
                    _errorMessage.value = null
                } catch (e: Exception) {
                    _errorMessage.value = "Error al procesar datos: ${e.message}"
                }
            }
        }
    }

    fun addItem(name: String, description: String, onComplete: () -> Unit) {
        val id = collection.document().id
        val item = Item(id, name, description)
        
        Log.d("ItemViewModel", "Intentando guardar en '${Constants.ITEMS_COLLECTION}': $name")
        
        collection.document(id).set(item)
            .addOnSuccessListener {
                Log.d("ItemViewModel", "Guardado exitoso")
                _errorMessage.value = null
                onComplete()
            }
            .addOnFailureListener { e ->
                Log.e("ItemViewModel", "Fallo al guardar: ${e.message}")
                _errorMessage.value = "No se pudo guardar: ${e.message}"
                // Llamamos a onComplete para desbloquear la UI incluso si falla
                onComplete()
            }
    }
}
