package com.idris.hunteramulti

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        findViewById<android.widget.Button>(R.id.btnAcc1).setOnClickListener {
            startActivity(Intent(this, ProfileActivity::class.java))
        }
        findViewById<android.widget.Button>(R.id.btnAcc2).setOnClickListener {
            startActivity(Intent(this, ProfileActivity2::class.java))
        }
        findViewById<android.widget.Button>(R.id.btnAcc3).setOnClickListener {
            startActivity(Intent(this, ProfileActivity3::class.java))
        }
        findViewById<android.widget.Button>(R.id.btnAcc4).setOnClickListener {
            startActivity(Intent(this, ProfileActivity4::class.java))
        }
    }
}
