package com.example.snakeapp


import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity


class AuthActivity: AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_auth)


        val emailEt = findViewById<EditText>(R.id.email)
        val usernameEt = findViewById<EditText>(R.id.username)
        val passwordEt = findViewById<EditText>(R.id.password)
        val btnLogin = findViewById<Button>(R.id.btnLogin)
        val btnRegister = findViewById<Button>(R.id.btnRegister)


        btnRegister.setOnClickListener {
            val email = emailEt.text.toString().trim()
            val username = usernameEt.text.toString().trim().ifEmpty { "Player" }
            val pass = passwordEt.text.toString()
            if (email.isEmpty() || pass.isEmpty()) {
                Toast.makeText(this, "Enter email and password", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            val ok = Storage.register(this, email, username, pass)
            if (!ok) Toast.makeText(this, "User exists", Toast.LENGTH_SHORT).show() else {
                startActivity(Intent(this, HomeActivity::class.java))
                finish()
            }
        }


        btnLogin.setOnClickListener {
            val email = emailEt.text.toString().trim()
            val pass = passwordEt.text.toString()
            if (email.isEmpty() || pass.isEmpty()) {
                Toast.makeText(this, "Enter email and password", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            val ok = Storage.login(this, email, pass)
            if (!ok) Toast.makeText(this, "Invalid credentials", Toast.LENGTH_SHORT).show() else {
                startActivity(Intent(this, HomeActivity::class.java))
                finish()
            }
        }
    }
}