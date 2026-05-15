package com.virasat.namma.ui.navigation

import androidx.compose.runtime.Composable
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.virasat.namma.ui.detail.SiteDetailScreen
import com.virasat.namma.ui.discovery.DiscoveryScreen
import com.virasat.namma.ui.passport.PassportScreen
import com.virasat.namma.ui.scanner.QRScannerScreen
import com.virasat.namma.viewmodel.HeritageViewModel
import com.virasat.namma.viewmodel.PassportViewModel

@Composable
fun VirasatNavGraph() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = "discovery"
    ) {
        // Site Discovery (Explore)
        composable("discovery") {
            val viewModel: HeritageViewModel = hiltViewModel()
            DiscoveryScreen(
                viewModel = viewModel,
                onSiteClick = { site ->
                    navController.navigate("detail/${site.id}")
                }
            )
        }

        // Information Hub (Detail)
        composable(
            route = "detail/{siteId}",
            arguments = listOf(navArgument("siteId") { type = NavType.StringType })
        ) { backStackEntry ->
            val siteId = backStackEntry.arguments?.getString("siteId") ?: ""
            val viewModel: HeritageViewModel = hiltViewModel()
            SiteDetailScreen(
                siteId = siteId,
                viewModel = viewModel,
                onBack = { navController.popBackStack() }
            )
        }

        // QR Scanner
        composable("scanner") {
            val viewModel: PassportViewModel = hiltViewModel()
            QRScannerScreen(
                viewModel = viewModel,
                onNavigateToSite = { siteId ->
                    navController.navigate("detail/$siteId") {
                        popUpTo("discovery")
                    }
                }
            )
        }

        // Digital Passport
        composable("passport") {
            val viewModel: HeritageViewModel = hiltViewModel()
            PassportScreen(
                viewModel = viewModel,
                onBack = { navController.popBackStack() }
            )
        }
    }
}
