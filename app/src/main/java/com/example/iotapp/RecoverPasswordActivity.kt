package com.example.iotapp

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity

class RecoverPasswordActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_recover_password)

        val etEmailRec = findViewById<EditText>(R.id.etEmailRec)
        val btnSend = findViewById<Button>(R.id.btnSendRecover)
        val btnBack = findViewById<Button>(R.id.btnBackRec)

        btnSend.setOnClickListener {
            val email = etEmailRec.text.toString().trim()
            val msg = if (email.isNotEmpty())
                "Se envió enlace de recuperación (simulado) a: $email"
            else
                "Ingresa un correo válido."

            AlertDialog.Builder(this)
                .setTitle("Recuperar Clave")
                .setMessage(msg)
                .setPositiveButton("Aceptar", null)
                .show()
        }

        // Botón Volver
        btnBack.setOnClickListener {
            finish()
        }
    }
}
