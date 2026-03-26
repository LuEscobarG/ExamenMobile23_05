package com.ucb.app.tiendapaquetes.presentation.state

sealed interface TiendaPaquetesEffect {
    data class ShowToast(val message: String) : TiendaPaquetesEffect
    object NavigateBack : TiendaPaquetesEffect
}