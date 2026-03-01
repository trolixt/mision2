package com.example.mision2

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel

class ReservaViewModel : ViewModel() {

    // Empezamos con 20 cupos según la Misión 2
    private val _cuposDisponibles = MutableLiveData<Int>(20)
    val cuposDisponibles: LiveData<Int> get() = _cuposDisponibles

    // Estado del botón (activado/desactivado)
    private val _botonHabilitado = MutableLiveData<Boolean>(true)
    val botonHabilitado: LiveData<Boolean> get() = _botonHabilitado

    // Mensaje que verá el usuario
    private val _mensajeEstado = MutableLiveData<String>("Cupos disponibles")
    val mensajeEstado: LiveData<String> get() = _mensajeEstado

    fun realizarReserva() {
        val cantidadActual = _cuposDisponibles.value ?: 0

        if (cantidadActual > 0) {
            val nuevoTotal = cantidadActual - 1
            _cuposDisponibles.value = nuevoTotal

            // Si llega a 0, actualizamos el mensaje y desactivamos el botón
            if (nuevoTotal == 0) {
                _mensajeEstado.value = "Agotado"
                _botonHabilitado.value = false
            }
        }
    }
}