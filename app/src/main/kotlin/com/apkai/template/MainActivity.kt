package com.apkai.template

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val titleText = findViewById<TextView>(R.id.titleText)
        val actionButton = findViewById<Button>(R.id.actionButton)

        actionButton.setOnClickListener {
            Toast.makeText(this, "${titleText.text} ishga tushdi!", Toast.LENGTH_SHORT).show()
        }
    }
}
