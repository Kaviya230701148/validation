package com.example.validation

import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val usernameInput = findViewById<EditText>(R.id.etUsername)
        val idInput = findViewById<EditText>(R.id.etId)
        val button = findViewById<Button>(R.id.btnValidate)
        val resultText = findViewById<TextView>(R.id.tvResult)

        button.setOnClickListener {

            val username = usernameInput.text.toString().trim()
            val id = idInput.text.toString().trim()

            // i) Check empty fields
            if (username.isEmpty() || id.isEmpty()) {
                resultText.text = "Both fields are required"
                return@setOnClickListener
            }

            // ii) Username should contain only alphabets
            if (!username.matches(Regex("^[a-zA-Z]+$"))) {
                resultText.text = "Username must contain only alphabets"
                return@setOnClickListener
            }

            // iii) ID must be exactly 4 digits
            if (!id.matches(Regex("^\\d{4}$"))) {
                resultText.text = "ID must be exactly 4 digits"
                return@setOnClickListener
            }

            resultText.text = "Validation Successful ✅"
        }
    }
}