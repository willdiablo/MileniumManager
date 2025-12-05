package com.example.mileniummanager

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
// @Author : willdiablo
//  @Description : me quedo bien chido mi proyecto apoco no jijiji
// para control escolar y mejor manejo de datos
// (//_0)
class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_menu)

        val buttonGestionAlumnos = findViewById<Button>(R.id.button_gestion_alumnos)
        val buttonGestionProfesores = findViewById<Button>(R.id.button_gestion_profesores)
        val buttonControlMaterias = findViewById<Button>(R.id.button_control_materias)
        val buttonCalendarioEscolar = findViewById<Button>(R.id.button_calendario_escolar)
        val buttonHorarios = findViewById<Button>(R.id.button_horarios)
        val buttonEventos = findViewById<Button>(R.id.button_eventos)

        val alumnosIntent = Intent(this, AlumnosActivity::class.java)
        buttonGestionAlumnos.setOnClickListener {
            startActivity(alumnosIntent)
        }

        val profesoresIntent = Intent(this, ProfesoresActivity::class.java)
        buttonGestionProfesores.setOnClickListener {
            startActivity(profesoresIntent)
        }

        val materiasIntent = Intent(this, MateriasActivity::class.java)
        buttonControlMaterias.setOnClickListener {
            startActivity(materiasIntent)
        }

        val calendarioIntent = Intent(this, CalendarioActivity::class.java)
        buttonCalendarioEscolar.setOnClickListener {
            startActivity(calendarioIntent)
        }

        val horariosIntent = Intent(this, HorariosActivity::class.java)
        buttonHorarios.setOnClickListener {
            startActivity(horariosIntent)
        }

        val eventosIntent = Intent(this, EventosActivity::class.java)
        buttonEventos.setOnClickListener {
            startActivity(eventosIntent)
        }
    }
}
