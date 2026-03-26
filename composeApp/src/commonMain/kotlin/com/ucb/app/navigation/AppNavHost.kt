package com.ucb.app.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.ucb.app.crypto.presentation.screen.CryptoScreen

@Composable
fun AppNavHost() {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = NavRoute.Crypto) {
        composable<NavRoute.Crypto> {
            CryptoScreen()
        }
        
        // Se comentan las rutas de Movie para centrar el desarrollo en Crypto
        /*
        composable<NavRoute.Movie> {
            // MovieScreen(...)
        }
        composable<NavRoute.MovieDetail> {
            // MovieDetailScreen(...)
        }
        */
        
        composable<NavRoute.Github> {
            // GithubScreen()
        }
        composable<NavRoute.Profile> { }
        composable<NavRoute.ProfileEdit> { }
    }
}
