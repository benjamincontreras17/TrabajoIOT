package com.example.iotapp

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class ViewNewsActivity : AppCompatActivity() {

    private lateinit var txtTitulo: TextView
    private lateinit var txtResumen: TextView
    private lateinit var txtContenido: TextView
    private lateinit var txtAutor: TextView
    private lateinit var txtFecha: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_view_news)

        txtTitulo = findViewById(R.id.txtViewTitulo)
        txtResumen = findViewById(R.id.txtViewResumen)
        txtContenido = findViewById(R.id.txtViewContenido)
        txtAutor = findViewById(R.id.txtViewAutor)
        txtFecha = findViewById(R.id.txtViewFecha)

        val titulo = intent.getStringExtra("titulo")
        val resumen = intent.getStringExtra("resumen")
        val contenido = intent.getStringExtra("contenido")
        val autor = intent.getStringExtra("autor")
        val fecha = intent.getStringExtra("fecha")

        txtTitulo.text = titulo
        txtResumen.text = resumen
        txtContenido.text = contenido
        txtAutor.text = "Autor: $autor"
        txtFecha.text = "Fecha: $fecha"
    }
}
