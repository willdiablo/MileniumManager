package com.example.mileniummanager

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView

class HorariosActivity : AppCompatActivity() {

    private val listaHorarios = listOf(
        R.drawable.horario_derecho,
        R.drawable.horario_sistenas,
        R.drawable.horario_criminologia
    )

    private val nombresHorarios = listOf(
        "Horario Derecho",
        "Horario Sistemas",
        "Horario Criminología"
    )

    private var indiceActual = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_horarios)

        val imageViewHorario = findViewById<ImageView>(R.id.imageView_horario)
        val buttonAnterior = findViewById<Button>(R.id.button_anterior)
        val buttonSiguiente = findViewById<Button>(R.id.button_siguiente)
        val textViewTitulo = findViewById<TextView>(R.id.textView_titulo_horario)

        fun actualizarVista() {
            imageViewHorario.setImageResource(listaHorarios[indiceActual])
            textViewTitulo.text = "${nombresHorarios[indiceActual]} (${indiceActual + 1}/${listaHorarios.size})"
        }

        actualizarVista()

        // Al hacer clic en la imagen, abrirla en pantalla completa
        imageViewHorario.setOnClickListener {
            val intent = Intent(this, FullScreenImageActivity::class.java)
            intent.putExtra("IMAGE_ID", listaHorarios[indiceActual])
            startActivity(intent)
        }

        buttonSiguiente.setOnClickListener {
            if (indiceActual < listaHorarios.size - 1) {
                indiceActual++
                actualizarVista()
            }
        }

        buttonAnterior.setOnClickListener {
            if (indiceActual > 0) {
                indiceActual--
                actualizarVista()
            }
        }
    }
}
