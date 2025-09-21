package com.example.xpenzo

import android.annotation.SuppressLint
import android.content.Intent
import android.graphics.Color
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.ImageView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity

class MainActivity2 : AppCompatActivity() {
    private val images = arrayOf(
        R.drawable.one1,
        R.drawable.teo2,
        R.drawable.three3
    )
    private var currentIndex = 0
    private var nextClickCount = 0

    @SuppressLint("UseKtx", "MissingInflatedId")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main2)

        val imageView = findViewById<ImageView>(R.id.imageview1)
        val myButton = findViewById<Button>(R.id.myButton)
        val backButton = findViewById<Button>(R.id.myButton2)
        val skipbtn = findViewById<Button>(R.id.skipbtn)
        backButton.visibility = View.INVISIBLE
        imageView.setImageResource(images[currentIndex])

        myButton.setBackgroundColor(Color.parseColor("#00ab4f"))
        myButton.setOnClickListener {
            if (currentIndex < images.size - 1) {
                currentIndex++
                imageView.setImageResource(images[currentIndex])
                backButton.visibility = View.VISIBLE
                if (currentIndex == images.size - 1) {
                }
            }

            nextClickCount++
            if (nextClickCount == 3) {
                val intent = Intent(this, MainActivity3::class.java)
                startActivity(intent)
                finish()
            }
        }

        backButton.setOnClickListener {
            if (currentIndex > 0) {
                currentIndex--
                imageView.setImageResource(images[currentIndex])
            }
            if (currentIndex == 0) {
                backButton.visibility = View.INVISIBLE
            }
        }

        skipbtn.setOnClickListener {
            val intent = Intent(this, MainActivity3::class.java)
            startActivity(intent)
            finish()
        }
    }
}
