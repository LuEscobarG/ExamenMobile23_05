package com.ucb.app.tiendapaquetes.presentation.state

data class TiendaPaquetesState(
    val isLoading: Boolean = false,
    // Datos crudos que luego formatearemos o que ya vienen listos para la UI
    val saldoBs: String = "0.00",
    val megasDisponibles: String = "0.00",
    val minutosDisponibles: String = "00:00",
    val smsDisponibles: String = "0",
    val error: String? = null
)