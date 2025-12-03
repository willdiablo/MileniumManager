package com.example.mileniummanager

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.view.View
import android.widget.AdapterView
import android.widget.ArrayAdapter
import android.widget.Spinner
import android.widget.TextView

data class Profesor(val nombreCompleto: String, val materia: String, val dias: String)

class ProfesoresActivity : AppCompatActivity() {

    private val listaProfesores = listOf(
        Profesor("Selecciona un profesor", "", ""), // Opción por defecto
        Profesor("Alexi Salgado Paz", "Seguridad informática", "martes, jueves y viernes"),
        Profesor("Teresa Lopez Reyes", "Interfaces hombre-maquina", "miércoles y jueves"),
        Profesor("Laura Castillo Lopez", "Ingeniería de software", "martes y jueves"),
        Profesor("Jose F. Amado Guzman", "Gestión de la tecnología e innovación", "miércoles y viernes"),
        Profesor("Gustavo Marquez Lopez", "Metodología de la investigación II", "martes y miércoles")
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_profesores)

        val spinnerProfesores = findViewById<Spinner>(R.id.spinner_profesores)
        val textViewResultado = findViewById<TextView>(R.id.textView_resultado_profesor)

        // Crear lista solo con los nombres para el Spinner
        val nombresProfesores = listaProfesores.map { it.nombreCompleto }

        val adapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, nombresProfesores)
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        spinnerProfesores.adapter = adapter

        spinnerProfesores.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
            override fun onItemSelected(parent: AdapterView<*>, view: View?, position: Int, id: Long) {
                // Si es la opción por defecto (posición 0), borramos el texto
                if (position == 0) {
                    textViewResultado.text = ""
                } else {
                    val profesor = listaProfesores[position]
                    textViewResultado.text = "Materia: ${profesor.materia}\nDías: ${profesor.dias}"
                }
            }

            override fun onNothingSelected(parent: AdapterView<*>) {
                // No hacer nada
            }
        }
    }
}
