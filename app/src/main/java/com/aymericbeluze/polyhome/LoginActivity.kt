package com.aymericbeluze.polyhome

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class LoginActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_login)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        findViewById<Button>(R.id.buttonLogin).setOnClickListener {
            login()
        }
    }

    private fun login() {
        val login = findViewById<EditText>(R.id.editLogin).text.toString()
        val password = findViewById<EditText>(R.id.editPassword).text.toString()
        if (login.isBlank() || password.isBlank()) {
            Toast.makeText(this, "Remplis les deux champs", Toast.LENGTH_SHORT).show()
            return
        }
        Api().post<LoginData, LoginResponse>("https://polyhome.lesmoulinsdudev.com/api/users/auth", LoginData(login, password), ::loginResult)
    }

    private fun loginResult(responseCode: Int, response: LoginResponse?) {
        runOnUiThread {
            if (responseCode == 200 && response != null) {
                getSharedPreferences("polyhome", MODE_PRIVATE).edit().putString("token", response.token).apply()
                Toast.makeText(this, "Connexion réussie", Toast.LENGTH_SHORT).show()
                finish()
            } else {
                val message = if (responseCode == 400) {
                    "Données incorrectes"
                } else if (responseCode == 404) {
                    "Identifiant ou mot de passe inconnu"
                } else {
                    "Erreur de connexion ($responseCode)"
                }
                Toast.makeText(this, message, Toast.LENGTH_SHORT).show()
            }
        }
    }
}