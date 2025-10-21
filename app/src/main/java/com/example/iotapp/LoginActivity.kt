package com.example.iotapp

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity

class LoginActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)

        val etUser = findViewById<EditText>(R.id.etUser)
        val etPassword = findViewById<EditText>(R.id.etPassword)
        val btnLogin = findViewById<Button>(R.id.btnLogin)
        val btnGoRegister = findViewById<Button>(R.id.btnGoRegister)
        val btnGoRecover = findViewById<Button>(R.id.btnGoRecover)

        // AlertDialog de inicio de sesión (simulado)
        btnLogin.setOnClickListener {
            val user = etUser.text.toString().trim()
            val pass = etPassword.text.toString().trim()

            val msg = if (user.isNotEmpty() && pass.isNotEmpty())
                "Inicio de sesión simulado correctamente.\nUsuario: $user"
            else
                "Por favor, completa usuario y contraseña."

            AlertDialog.Builder(this)
                .setTitle("Inicio de Sesión")
                .setMessage(msg)
                .setPositiveButton("Aceptar", null)
                .show()
        }

        // Navegar a Registrar cuenta
        btnGoRegister.setOnClickListener {
            startActivity(Intent(this, RegisterActivity::class.java))
        }

        // Navegar a Recuperar clave
        btnGoRecover.setOnClickListener {
            startActivity(Intent(this, RecoverPasswordActivity::class.java))
        }
    }
}
