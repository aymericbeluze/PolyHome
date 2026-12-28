package com.aymericbeluze.polyhome

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class RegisterActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_register)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        findViewById<Button>(R.id.buttonRegister).setOnClickListener {
            register()
        }
    }

    private fun register() {
        val login = findViewById<EditText>(R.id.editLogin).text.toString()
        val password = findViewById<EditText>(R.id.editPassword).text.toString()
        if (login.isBlank() || password.isBlank()) {
            Toast.makeText(this, "Remplis les deux champs", Toast.LENGTH_SHORT).show()
            return
        }
        Api().post<RegisterData>("https://polyhome.lesmoulinsdudev.com/api/users/register", RegisterData(login, password), ::registerResult)
    }

    private fun registerResult(responseCode: Int) {
        runOnUiThread {
            val message = if (responseCode == 200) {
                "Compte créé !"
            } else if (responseCode == 400) {
                "Données incorrectes"
            } else if (responseCode == 409) {
                "Cet identifiant est déjà utilisé"
            } else {
                "Erreur du serveur ($responseCode)"
            }
            Toast.makeText(this, message, Toast.LENGTH_SHORT).show()
            if (responseCode == 200) {
                finish()
            }
        }
    }
}