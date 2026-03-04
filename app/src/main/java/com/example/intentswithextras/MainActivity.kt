package com.example.intentswithextras

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.CheckBox
import android.widget.EditText
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val edtMessage = findViewById<EditText>(R.id.edtMessage)
        val btnSend = findViewById<Button>(R.id.btnSend)


        val chkPremium = findViewById<CheckBox>(R.id.chkPremium)
        val edtBalance = findViewById<EditText>(R.id.edtBalance)


        btnSend.setOnClickListener {
            val message = edtMessage.text.toString()


            val isPremiumUser = chkPremium.isChecked
            val accountBalance = edtBalance.text.toString().toDouble()


            Log.d("EXTRAS_SENT", "Premium: $isPremiumUser")
            Log.d("EXTRAS_SENT", "Balance: $accountBalance")


            val intent = Intent(this@MainActivity, DetailActivity::class.java)
            intent.putExtra("message", message)
            intent.putExtra("imageResId", R.drawable.stitch)


            intent.putExtra("isPremiumUser", isPremiumUser)
            intent.putExtra("accountBalance", accountBalance)


            startActivity(intent)
        }

    }
}