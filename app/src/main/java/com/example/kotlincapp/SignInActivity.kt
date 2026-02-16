package com.example.kotlincapp

import android.content.Intent
import android.os.Bundle
import android.util.Patterns
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity

class SignInActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_sign_in)


        val name = findViewById<EditText>(R.id.name)
        val email = findViewById<EditText>(R.id.email)
        val phone = findViewById<EditText>(R.id.Phone)
        val password = findViewById<EditText>(R.id.password)
        val signIn = findViewById<Button>(R.id.signInBtn)

        signIn.setOnClickListener {
            if (name.text.isEmpty() ||
                email.text.isEmpty() ||
                phone.text.isEmpty() ||
                password.text.isEmpty()
            ) {

                Toast.makeText(this, "All fields required", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            if (!Patterns.EMAIL_ADDRESS.matcher(email.text).matches()) {
                email.error = "invalid email"
                return@setOnClickListener
            }

            if (phone.text.length < 9) {
                phone.error = "phone must be atleat 9 characters"
                return@setOnClickListener
            }

            if (password.text.length < 8) {
                password.error = "password must be atleat 8 characters"
                return@setOnClickListener
            }
            startActivity(Intent(this, LoginActivity::class.java))

        }
    }
    }
