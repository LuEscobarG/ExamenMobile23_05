package com.ucb.app.crypto.data.dto

import kotlinx.serialization.Serializable

@Serializable
data class CryptoResponseDto(
    val results: List<CryptoDto>
)
