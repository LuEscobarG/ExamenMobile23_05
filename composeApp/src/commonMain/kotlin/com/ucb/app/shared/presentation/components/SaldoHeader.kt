package com.ucb.app.shared.presentation.components

// Ajusta el paquete a tu proyecto

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material.icons.filled.Public
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun SaldoHeader(
    saldoBs: String,
    megas: String,
    minutos: String,
    sms: String,
    // El Modifier siempre debe ser el último parámetro opcional en un componente reutilizable
    modifier: Modifier = Modifier
) {
    // Colores aproximados de la app de Viva
    val colorMorado = Color(0xFF5A3E92)
    val colorVerde = Color(0xFFA1C13E)

    Column(
        modifier = modifier.fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // 1. Saldo Principal
        Text(
            text = "Saldo Bs $saldoBs",
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold,
            color = colorMorado
        )

        Spacer(modifier = Modifier.height(8.dp))

        // 2. Fila de Detalles (MB, MIN, SMS)
        Row(
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Usamos un sub-componente privado para no repetir código
            DetalleIconoTexto(
                icon = Icons.Default.Public,
                text = "$megas MB",
                iconColor = colorVerde,
                textColor = colorMorado
            )
            DetalleIconoTexto(
                icon = Icons.Default.Phone,
                text = "$minutos MIN",
                iconColor = colorVerde,
                textColor = colorMorado
            )
            DetalleIconoTexto(
                icon = Icons.Default.Email,
                text = "$sms SMS",
                iconColor = colorVerde,
                textColor = colorMorado
            )
        }
    }
}

// Sub-componente privado: Solo vive aquí para ayudar a construir el SaldoHeader
@Composable
private fun DetalleIconoTexto(
    icon: ImageVector,
    text: String,
    iconColor: Color,
    textColor: Color
) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(4.dp)
    ) {
        Icon(
            imageVector = icon,
            contentDescription = null,
            tint = iconColor,
            modifier = Modifier.size(16.dp)
        )
        Text(
            text = text,
            fontSize = 14.sp,
            fontWeight = FontWeight.Medium,
            color = textColor
        )
    }
}