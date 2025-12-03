package com.example.mileniummanager

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.ImageView

class EventosActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_eventos)

        val imageViewEvento = findViewById<ImageView>(R.id.imageView_evento)

        imageViewEvento.setOnClickListener {
            val intent = Intent(this, FullScreenImageActivity::class.java)
            intent.putExtra("IMAGE_ID", R.drawable.evento)
            startActivity(intent)
        }
    }
}
