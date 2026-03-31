package com.example.lab08

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class ProfileActivity : AppCompatActivity() {

    private lateinit var welcomeText: TextView
    private lateinit var phoneField: EditText
    private lateinit var emailField: EditText
    private lateinit var addressField: EditText
    private lateinit var callButton: Button
    private lateinit var emailButton: Button
    private lateinit var mapButton: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_profile)

        welcomeText = findViewById(R.id.welcomeText)
        phoneField = findViewById(R.id.phoneField)
        emailField = findViewById(R.id.emailField)
        addressField = findViewById(R.id.addressField)
        callButton = findViewById(R.id.callButton)
        emailButton = findViewById(R.id.emailButton)
        mapButton = findViewById(R.id.mapButton)

        // Show username
        val username = UserRepository.username
        welcomeText.text = "Welcome back $username"

        // Handle deep link
        val data = intent?.data
        if (data != null) {
            val phone = data.getQueryParameter("phone")
            val email = data.getQueryParameter("email")
            val address = data.getQueryParameter("address")

            if (phone != null) phoneField.setText(phone)
            if (email != null) emailField.setText(email)
            if (address != null) addressField.setText(address)
        }

        // Call Intent
        callButton.setOnClickListener {
            val phone = phoneField.text.toString()
            val intent = Intent(Intent.ACTION_DIAL, Uri.parse("tel:$phone"))
            startActivity(intent)
        }

        // Email Intent
        emailButton.setOnClickListener {
            val email = emailField.text.toString()
            val intent = Intent(Intent.ACTION_SENDTO, Uri.parse("mailto:$email"))
            startActivity(intent)
        }

        // Map Intent
        mapButton.setOnClickListener {
            val address = addressField.text.toString()
            val uri = Uri.parse("geo:0,0?q=$address")
            val intent = Intent(Intent.ACTION_VIEW, uri)
            startActivity(intent)
        }
    }
}