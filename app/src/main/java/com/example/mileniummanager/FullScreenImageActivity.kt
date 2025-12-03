package com.example.mileniummanager

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.ImageButton

class FullScreenImageActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_full_screen_image)

        val imageView = findViewById<TouchImageView>(R.id.imageView_fullscreen)
        val closeButton = findViewById<ImageButton>(R.id.button_close)

        // Recibir el ID de la imagen desde el Intent
        val imageResId = intent.getIntExtra("IMAGE_ID", 0)
        if (imageResId != 0) {
            imageView.setImageResource(imageResId)
        }

        closeButton.setOnClickListener {
            finish()
        }
    }
}
