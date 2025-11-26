package com.example.iotapp

import android.util.Log
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore

class FirebaseHelper {

    val auth: FirebaseAuth = FirebaseAuth.getInstance()
    val db: FirebaseFirestore = FirebaseFirestore.getInstance()

    // Crear usuario en Authentication + Firestore
    fun registrarUsuario(
        email: String,
        password: String,
        nombre: String,
        callback: (Boolean, String) -> Unit
    ) {
        auth.createUserWithEmailAndPassword(email, password)
            .addOnSuccessListener { result ->

                val uid = result.user?.uid ?: ""

                val data = hashMapOf(
                    "uid" to uid,
                    "email" to email,
                    "nombre" to nombre
                )

                db.collection("usuarios").document(uid)
                    .set(data)
                    .addOnSuccessListener {
                        callback(true, "Usuario registrado")
                    }
                    .addOnFailureListener {
                        callback(false, "Error al guardar datos")
                    }

            }
            .addOnFailureListener {
                callback(false, it.message ?: "Error desconocido")
            }
    }

    // Iniciar sesión
    fun login(email: String, password: String, callback: (Boolean, String) -> Unit) {
        auth.signInWithEmailAndPassword(email, password)
            .addOnSuccessListener {
                callback(true, "Inicio de sesión correcto")
            }
            .addOnFailureListener {
                callback(false, it.message ?: "Error en login")
            }
    }

    // Guardar noticia en Firestore
    fun agregarNoticia(noticia: News, callback: (Boolean, String) -> Unit) {
        db.collection("noticias")
            .add(noticia)
            .addOnSuccessListener {
                callback(true, "Noticia agregada correctamente")
            }
            .addOnFailureListener { e ->
                callback(false, e.message ?: "Error al agregar noticia")
            }
    }

    // Obtener lista de noticias
    fun obtenerNoticias(callback: (List<News>) -> Unit) {
        db.collection("noticias")
            .get()
            .addOnSuccessListener { result ->
                val lista = mutableListOf<News>()
                for (doc in result) {
                    val noticia = doc.toObject(News::class.java)
                    lista.add(noticia)
                }
                callback(lista)
            }
            .addOnFailureListener {
                callback(emptyList())
            }
    }
}
