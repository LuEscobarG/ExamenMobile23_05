package com.ucb.app.tiendapaquetes.presentation.state

sealed interface TiendaPaquetesEvent {
    object OnLoadData : TiendaPaquetesEvent
    // Aquí podrías agregar: data class OnPaqueteClick(val paqueteId: String) : TiendaPaquetesEvent
}