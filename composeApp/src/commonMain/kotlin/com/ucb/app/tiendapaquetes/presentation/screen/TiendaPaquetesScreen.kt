package com.ucb.app.tiendapaquetes.presentation.screen


import androidx.compose.foundation.layout.*
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
// IMPORTANTE: Asegúrate de importar el SaldoHeader de tu carpeta shared
import com.ucb.app.shared.presentation.components.SaldoHeader
import com.ucb.app.tiendapaquetes.presentation.viewmodel.TiendaPaquetesViewModel
import org.koin.compose.viewmodel.koinViewModel

@Composable
fun TiendaPaquetesScreen(
    // Inyectamos el ViewModel con Koin
    viewModel: TiendaPaquetesViewModel = koinViewModel()
) {
    // Escuchamos el estado reactivo del ViewModel
    val state by viewModel.state.collectAsState()

    Scaffold(
        modifier = Modifier.fillMaxSize()
    ) { innerPadding ->

        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            if (state.isLoading) {
                // Si está cargando, mostramos un indicador en el centro
                CircularProgressIndicator(modifier = Modifier.align(Alignment.Center))
            } else {
                // Si ya cargó, mostramos nuestro contenido usando una Columna
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(top = 16.dp)
                ) {
                    // ¡Aquí llamamos a nuestro componente reutilizable!
                    SaldoHeader(
                        saldoBs = state.saldoBs,
                        megas = state.megasDisponibles,
                        minutos = state.minutosDisponibles,
                        sms = state.smsDisponibles,
                        // Le damos un padding lateral para que no toque los bordes del celular
                        modifier = Modifier.padding(horizontal = 16.dp)
                    )

                    // Aquí abajo vendrían las pestañas y las tarjetas verdes más adelante...
                }
            }
        }
    }
}