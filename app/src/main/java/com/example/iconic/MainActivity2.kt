package com.example.iconic

import android.content.Intent
import android.os.Bundle
import android.view.View
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity2 : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main2)

        findViewById<View>(R.id.btn_login).setOnClickListener {
            startActivity(Intent(this, MainActivity4::class.java))
        }

        findViewById<View>(R.id.signup_redirect).setOnClickListener {
            startActivity(Intent(this, MainActivity3::class.java))
        }
    }
}