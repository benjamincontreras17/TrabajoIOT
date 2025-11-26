package com.example.iotapp

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity

class RegisterActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_register)

        val etUserReg = findViewById<EditText>(R.id.etUserReg)
        val etEmailReg = findViewById<EditText>(R.id.etEmailReg)
        val etPasswordReg = findViewById<EditText>(R.id.etPasswordReg)
        val btnRegister = findViewById<Button>(R.id.btnRegister)
        val btnBack = findViewById<Button>(R.id.btnBackReg)

        btnRegister.setOnClickListener {
            val user = etUserReg.text.toString().trim()
            val email = etEmailReg.text.toString().trim()
            val pass = etPasswordReg.text.toString().trim()

            val msg = if (user.isNotEmpty() && email.isNotEmpty() && pass.isNotEmpty())
                "Cuenta registrada (simulado) para: $user\nSe enviará confirmación a: $email"
            else
                "Completa usuario, correo y contraseña."

            AlertDialog.Builder(this)
                .setTitle("Registro")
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
