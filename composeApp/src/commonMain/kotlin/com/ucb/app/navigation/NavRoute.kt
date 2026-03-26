package com.ucb.app.navigation

import kotlinx.serialization.Serializable

@Serializable
sealed class NavRoute {

    @Serializable
    object Profile: NavRoute()

    @Serializable
    object ProfileEdit: NavRoute()

    @Serializable
    object Github: NavRoute()

    @Serializable
    object Movie: NavRoute()

    @Serializable
    data class MovieDetail(val id: String) : NavRoute()

    @Serializable
    object Crypto: NavRoute()
}
