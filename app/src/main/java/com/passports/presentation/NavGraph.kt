package com.passports.presentation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.passports.presentation.camera.CameraScreen
import com.passports.presentation.map.MapScreen

sealed class Screen(val route: String) {
    object Map : Screen("map")
    object Camera : Screen("camera")
}

@Composable
fun NavGraph(
    navController: NavHostController,
    viewModel: MainViewModel
) {
    val places by viewModel.places.collectAsState()
    val showLottieOverlay by viewModel.showLottieOverlay.collectAsState()
    val unlockedRarity by viewModel.unlockedRarity.collectAsState()

    NavHost(
        navController = navController,
        startDestination = Screen.Map.route
    ) {
        composable(Screen.Map.route) {
            MapScreen(
                places = places,
                onPlaceClick = { /* Can show details if implemented */ },
                onCameraClick = { navController.navigate(Screen.Camera.route) },
                onDropTestPin = { lat, lon -> viewModel.dropTestPin(lat, lon) },
                showLottieOverlay = showLottieOverlay,
                unlockedRarity = unlockedRarity,
                onOverlayDismissed = { viewModel.dismissOverlay() }
            )
        }
        composable(Screen.Camera.route) {
            CameraScreen(
                viewModel = viewModel,
                onBackClick = { navController.popBackStack() },
                onCaptureSuccess = {
                    navController.popBackStack()
                }
            )
        }
    }
}
