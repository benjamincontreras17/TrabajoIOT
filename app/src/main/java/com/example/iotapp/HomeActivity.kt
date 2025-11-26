package com.example.iotapp

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.floatingactionbutton.FloatingActionButton
import com.google.firebase.auth.FirebaseAuth

class HomeActivity : AppCompatActivity() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var adapter: NewsAdapter
    private val firebaseHelper = FirebaseHelper()
    private lateinit var btnAdd: FloatingActionButton
    private lateinit var btnLogout: FloatingActionButton

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_home)

        recyclerView = findViewById(R.id.recyclerNoticias)
        btnAdd = findViewById(R.id.btnAddNews)
        btnLogout = findViewById(R.id.btnLogout)

        recyclerView.layoutManager = LinearLayoutManager(this)
        adapter = NewsAdapter(emptyList()) { noticia ->
            val intent = Intent(this, ViewNewsActivity::class.java)
            intent.putExtra("titulo", noticia.titulo)
            intent.putExtra("resumen", noticia.resumen)
            intent.putExtra("contenido", noticia.contenido)
            intent.putExtra("autor", noticia.autor)
            intent.putExtra("fecha", noticia.fecha)
            startActivity(intent)
        }
        recyclerView.adapter = adapter

        cargarNoticias()

        btnAdd.setOnClickListener {
            startActivity(Intent(this, AddNewsActivity::class.java))
        }

        btnLogout.setOnClickListener {
            FirebaseAuth.getInstance().signOut()
            Toast.makeText(this, "Sesión cerrada", Toast.LENGTH_SHORT).show()
            startActivity(Intent(this, LoginActivity::class.java))
            finish()
        }
    }

    private fun cargarNoticias() {
        firebaseHelper.obtenerNoticias { lista ->
            adapter.actualizarLista(lista)
        }
    }
}
