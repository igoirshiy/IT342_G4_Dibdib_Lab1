package com.example.dibdibmobile

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.appcompat.app.AppCompatActivity

class RegisterActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.register)

        val etUsername = findViewById<EditText>(R.id.RegUsername)
        val etEmail = findViewById<EditText>(R.id.setRegEmail)
        val etPassword = findViewById<EditText>(R.id.setRegPassword)
        val btnRegister = findViewById<Button>(R.id.sbtnRegister)

        btnRegister.setOnClickListener {
            val username = etUsername.text.toString()
            val email = etEmail.text.toString()
            val password = etPassword.text.toString()
            // TODO: Handle registration logic
        }
    }
}
