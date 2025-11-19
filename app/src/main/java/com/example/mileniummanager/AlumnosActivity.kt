package com.example.mileniummanager

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.EditText
import android.widget.ListView
import androidx.appcompat.widget.SwitchCompat

class AlumnosActivity : AppCompatActivity() {

    private val alumnos = mutableListOf<String>()
    private lateinit var adapter: ArrayAdapter<String>

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_alumnos)

        val editTextNombreAlumno = findViewById<EditText>(R.id.editText_nombre_alumno)
        val switchStatusAlumno = findViewById<SwitchCompat>(R.id.switch_status_alumno)
        val buttonAddAlumno = findViewById<Button>(R.id.button_add_alumno)
        val listViewAlumnos = findViewById<ListView>(R.id.listView_alumnos)

        adapter = ArrayAdapter(this, android.R.layout.simple_list_item_1, alumnos)
        listViewAlumnos.adapter = adapter

        buttonAddAlumno.setOnClickListener {
            val nombre = editTextNombreAlumno.text.toString()
            val status = if (switchStatusAlumno.isChecked) "Activo" else "Inactivo"
            if (nombre.isNotEmpty()) {
                alumnos.add("$nombre - $status")
                adapter.notifyDataSetChanged()
                editTextNombreAlumno.text.clear()
            }
        }
    }
}
