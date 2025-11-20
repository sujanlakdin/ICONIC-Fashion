package com.example.iconic

import android.content.Intent
import android.os.Bundle
import android.view.View
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity

class MainActivity4 : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main4)


            findViewById<View>(R.id.cartbtn).setOnClickListener {
                val intent = Intent(this, MainActivity5::class.java)
                startActivity(intent)
            }

        findViewById<View>(R.id.cartbtn2).setOnClickListener {
            val intent = Intent(this, MainActivity5::class.java)
            startActivity(intent)
        }

        findViewById<View>(R.id.cartbtn3).setOnClickListener {
            val intent = Intent(this, MainActivity5::class.java)
            startActivity(intent)
        }

        findViewById<View>(R.id.cartbtn4).setOnClickListener {
            val intent = Intent(this, MainActivity5::class.java)
            startActivity(intent)
        }

        findViewById<View>(R.id.cartbtn5).setOnClickListener {
            val intent = Intent(this, MainActivity5::class.java)
            startActivity(intent)
        }

        findViewById<View>(R.id.user_ico).setOnClickListener {
            val intent = Intent(this, MainActivity10::class.java)
            startActivity(intent)
        }


    }
}