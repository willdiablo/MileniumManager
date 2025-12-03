package com.example.mileniummanager

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.view.View
import android.widget.AdapterView
import android.widget.ArrayAdapter
import android.widget.ListView
import android.widget.Spinner

class MateriasActivity : AppCompatActivity() {

    // Mapa de carreras y sus materias
    private val mapaMaterias = mapOf(
        "Selecciona una carrera" to emptyList(), // Opción por defecto
        "Sistemas Informáticos" to listOf(
            "Interfaces Hombre-Maquina",
            "Gestión de la tecnología e innovación",
            "Seguridad informática",
            "Ingeniería de software",
            "Metodología de la investigación II"
        ),
        "Criminología" to listOf(
            "Política criminal y prevención del delito",
            "Penología y sistema penitenciario",
            "Sistema de justicia penal, acusatorio y oral",
            "Psicofarmacología",
            "Medicina Forense y Tanatología",
            "Metodología de las ciencias forenses"
        ),
        "Derecho" to listOf(
            "Derecho Civil III",
            "Derecho Penal III",
            "Derecho Constitucional I",
            "Taller De Redacción Jurídica",
            "Inglés II",
            "Derecho Mercantil II",
            "Derecho Administrativo II",
            "Garantías Constitucionales"
        )
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_materias)

        val spinnerCarreras = findViewById<Spinner>(R.id.spinner_carreras)
        val listViewMaterias = findViewById<ListView>(R.id.listView_materias)

        // Configurar el adaptador para el Spinner (Menú desplegable)
        val carreras = mapaMaterias.keys.toList()
        val spinnerAdapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, carreras)
        spinnerAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        spinnerCarreras.adapter = spinnerAdapter

        // Configurar el adaptador para la ListView (Lista de materias)
        val listAdapter = ArrayAdapter(this, android.R.layout.simple_list_item_1, mutableListOf<String>())
        listViewMaterias.adapter = listAdapter

        // Escuchar la selección del Spinner
        spinnerCarreras.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
            override fun onItemSelected(parent: AdapterView<*>, view: View?, position: Int, id: Long) {
                val carreraSeleccionada = carreras[position]
                val materias = mapaMaterias[carreraSeleccionada] ?: emptyList()

                // Actualizar la lista de materias
                listAdapter.clear()
                listAdapter.addAll(materias)
                listAdapter.notifyDataSetChanged()
            }

            override fun onNothingSelected(parent: AdapterView<*>) {
                // No hacer nada
            }
        }
    }
}
