package com.example.iotapp

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class AddNewsActivity : AppCompatActivity() {

    private lateinit var txtTitulo: EditText
    private lateinit var txtResumen: EditText
    private lateinit var txtContenido: EditText
    private lateinit var txtAutor: EditText
    private lateinit var txtFecha: EditText
    private lateinit var btnGuardar: Button

    private val firebaseHelper = FirebaseHelper()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_add_news)

        txtTitulo = findViewById(R.id.txtAddTitulo)
        txtResumen = findViewById(R.id.txtAddResumen)
        txtContenido = findViewById(R.id.txtAddContenido)
        txtAutor = findViewById(R.id.txtAddAutor)
        txtFecha = findViewById(R.id.txtAddFecha)
        btnGuardar = findViewById(R.id.btnGuardarNoticia)

        btnGuardar.setOnClickListener {
            guardarNoticia()
        }
    }

    private fun guardarNoticia() {
        val titulo = txtTitulo.text.toString().trim()
        val resumen = txtResumen.text.toString().trim()
        val contenido = txtContenido.text.toString().trim()
        val autor = txtAutor.text.toString().trim()
        val fecha = txtFecha.text.toString().trim()

        if (titulo.isEmpty() || resumen.isEmpty() || contenido.isEmpty() ||
            autor.isEmpty() || fecha.isEmpty()
        ) {
            Toast.makeText(this, "Completa todos los campos", Toast.LENGTH_SHORT).show()
            return
        }

        val noticia = News(titulo, resumen, contenido, autor, fecha)

        firebaseHelper.agregarNoticia(noticia) { success, msg ->
            Toast.makeText(this, msg, Toast.LENGTH_SHORT).show()
            if (success) finish()
        }
    }
}
