package com.example.mileniummanager

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView

data class Profesor(val nombreCompleto: String, val materia: String, val dias: String)

class ProfesoresActivity : AppCompatActivity() {

    private val listaProfesores = listOf(
        Profesor("Alexi Salgado Paz", "Seguridad informática", "martes, jueves y viernes"),
        Profesor("Teresa Lopez Reyes", "Interfaces hombre-maquina", "miércoles y jueves"),
        Profesor("Laura Castillo Lopez", "Ingeniería de software", "martes y jueves"),
        Profesor("Jose F. Amado Guzman", "Gestión de la tecnología e innovación", "miércoles y viernes"),
        Profesor("Gustavo Marquez Lopez", "Metodología de la investigación II", "martes y miércoles")
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_profesores)

        val editTextNombre = findViewById<EditText>(R.id.editText_nombre_profesor)
        val buttonBuscar = findViewById<Button>(R.id.button_buscar_profesor)
        val textViewResultado = findViewById<TextView>(R.id.textView_resultado_profesor)

        buttonBuscar.setOnClickListener {
            val nombreBuscado = editTextNombre.text.toString().trim()
            if (nombreBuscado.isNotEmpty()) {
                val profesorEncontrado = listaProfesores.find { it.nombreCompleto.split(" ").first().equals(nombreBuscado, ignoreCase = true) }

                if (profesorEncontrado != null) {
                    textViewResultado.text = "Nombre: ${profesorEncontrado.nombreCompleto}\nMateria: ${profesorEncontrado.materia}\nDías: ${profesorEncontrado.dias}"
                } else {
                    textViewResultado.text = "No se encontró ningún profesor con ese nombre."
                }
            } else {
                textViewResultado.text = "Por favor, ingresa un nombre para buscar."
            }
        }
    }
}
