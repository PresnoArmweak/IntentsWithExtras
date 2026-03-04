package com.example.intentswithextras

import android.os.Bundle
import android.widget.ImageView
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class DetailActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_detail)


        val txtMessage = findViewById<TextView>(R.id.txtMessage)
        val imgDetail = findViewById<ImageView>(R.id.imgDetail)


        val txtPremium = findViewById<TextView>(R.id.txtPremium)
        val txtBalance = findViewById<TextView>(R.id.txtBalance)

        // Read extras
        val message = intent.getStringExtra("message")
        val imageResId = intent.getIntExtra("imageResId", 0)


        val isPremiumUser = intent.getBooleanExtra("isPremiumUser", false)
        val accountBalance = intent.getDoubleExtra("accountBalance", 0.0)

        txtMessage.text = message


        imgDetail.setImageResource(imageResId)



        txtPremium.text = "Premium User: $isPremiumUser"
        txtBalance.text = "Account Balance: $accountBalance"
    }
}