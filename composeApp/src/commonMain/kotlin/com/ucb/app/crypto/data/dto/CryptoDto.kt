package com.ucb.app.crypto.data.dto

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class CryptoDto(
    @SerialName("id") val id: String,
    @SerialName("name") val name: String,
    @SerialName("symbol") val symbol: String,
    @SerialName("image") val image: String,
    @SerialName("current_price") val price: Double? = 0.0,
    @SerialName("market_cap_rank") val marketCapRank: Int? = 0,
    @SerialName("price_change_24h") val priceChange24h: Double? = 0.0,
    @SerialName("high_24h") val high24h: Double? = 0.0,
    @SerialName("low_24h") val low24h: Double? = 0.0
)
