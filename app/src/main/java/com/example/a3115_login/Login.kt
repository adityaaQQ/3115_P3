package com.example.a3115_login

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class Login : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.login)

        val et_Username: EditText = findViewById (R.id.et_user)
        val et_Pass: EditText = findViewById (R.id.et_Pass)
        val btn_login: Button = findViewById (R.id.btn_login)
        val btn_daftar: Button = findViewById(R.id.btn_regis)

        btn_login.setOnClickListener {
            val username = et_Username.text.toString()

            val pindah : Intent= Intent(this, Dashboard:: class.java)

            pindah.putExtra("nama", username)

            startActivity(pindah)
        }

        btn_daftar.setOnClickListener {
            val intent = Intent(this, Register::class.java)
            startActivity(intent)
        }
    }
}