package com.example.mision2

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    // Conectamos con nuestro ViewModel en español
    private val viewModel: ReservaViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val tvMensaje = findViewById<TextView>(R.id.tvMensaje)
        val tvContadorCupos = findViewById<TextView>(R.id.tvContadorCupos)
        val btnReservar = findViewById<Button>(R.id.btnReservar)

        // Observamos los cambios en los cupos
        viewModel.cuposDisponibles.observe(this) { cupos ->
            tvContadorCupos.text = cupos.toString()
        }

        // Observamos el mensaje (Cupos disponibles / Agotado)
        viewModel.mensajeEstado.observe(this) { mensaje ->
            tvMensaje.text = mensaje
        }

        // Esta es la parte clave: activar o desactivar el botón
        viewModel.botonHabilitado.observe(this) { estaHabilitado ->
            btnReservar.isEnabled = estaHabilitado
        }

        btnReservar.setOnClickListener {
            viewModel.realizarReserva()
        }
    }
}