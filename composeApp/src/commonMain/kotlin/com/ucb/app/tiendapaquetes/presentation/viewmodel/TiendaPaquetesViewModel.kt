package com.ucb.app.tiendapaquetes.presentation.viewmodel



import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ucb.app.tiendapaquetes.presentation.state.TiendaPaquetesEffect
import com.ucb.app.tiendapaquetes.presentation.state.TiendaPaquetesEvent
import com.ucb.app.tiendapaquetes.presentation.state.TiendaPaquetesState
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class TiendaPaquetesViewModel : ViewModel() {

    // 1. Manejo del Estado (Única Fuente de Verdad)
    private val _state = MutableStateFlow(TiendaPaquetesState())
    val state: StateFlow<TiendaPaquetesState> = _state.asStateFlow()

    // 2. Manejo de Efectos Secundarios
    private val _effect = MutableSharedFlow<TiendaPaquetesEffect>()
    val effect = _effect.asSharedFlow()

    init {
        // Al crearse el ViewModel, lanzamos automáticamente el evento de carga
        onEvent(TiendaPaquetesEvent.OnLoadData)
    }

    // 3. Procesador de Eventos (MVI puro)
    fun onEvent(event: TiendaPaquetesEvent) {
        when (event) {
            is TiendaPaquetesEvent.OnLoadData -> loadDatosUsuario()
        }
    }

    private fun loadDatosUsuario() {
        viewModelScope.launch {
            // Ponemos la pantalla en estado de carga
            _state.update { it.copy(isLoading = true) }

            // Simulamos una llamada a red (API) o lectura de base de datos
            delay(1500)

            // Actualizamos el estado con los datos "reales" que vendrían del Caso de Uso
            _state.update {
                it.copy(
                    isLoading = false,
                    saldoBs = "72.70",
                    megasDisponibles = "2078.21",
                    minutosDisponibles = "00:00",
                    smsDisponibles = "0"
                )
            }
        }
    }
}