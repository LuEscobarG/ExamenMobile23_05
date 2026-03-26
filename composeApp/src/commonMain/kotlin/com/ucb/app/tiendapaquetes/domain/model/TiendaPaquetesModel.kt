package com.ucb.app.tiendapaquetes.domain.model

import kotlin.time.TimeMark

data class TiendaPaquetesModel(
    val saldo: Float,
    val megas: Float,
    val minutos: TimeMark,
    val sms: String,
    val titulo: String,
    val descripcion: String,
    val tiposPaquetes: List<String>,
) {
}