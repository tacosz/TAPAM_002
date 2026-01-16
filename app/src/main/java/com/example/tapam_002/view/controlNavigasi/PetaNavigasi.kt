package com.example.tapam_002.view.controlNavigasi

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.tapam_002.view.*

@Composable
fun PetaNavigasi(
    navController: NavHostController = rememberNavController()
) {
    NavHost(
        navController = navController,
        startDestination = "login"
    ) {
        composable("login") {
            HalamanLogin(
                onLoginSuccess = {
                    navController.navigate("home") {
                        popUpTo("login") { inclusive = true }
                    }
                }
            )
        }

        composable("home") {
            HalamanHome(
                onNavigateToProduk = { navController.navigate("produk") },
                onNavigateToPengirim = { navController.navigate("pengirim") },
                onNavigateToPengiriman = { navController.navigate("pengiriman") },
                onLogout = {
                    navController.navigate("login") {
                        popUpTo(0) { inclusive = true }
                    }
                }
            )
        }

        composable("produk") {
            HalamanProduk(
                onNavigateBack = { navController.navigateUp() }
            )
        }

        composable("pengirim") {
            HalamanPengirim(
                onNavigateBack = { navController.navigateUp() }
            )
        }

        composable("pengiriman") {
            HalamanPengiriman(
                onNavigateBack = { navController.navigateUp() }
            )
        }
    }
}
