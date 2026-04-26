package com.pearlink.app.ui.navigation

import androidx.compose.animation.*
import androidx.compose.animation.core.tween
import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.pearlink.app.ui.screens.connection.ConnectionScreen
import com.pearlink.app.ui.screens.home.HomeScreen
import com.pearlink.app.ui.screens.permissions.PermissionsScreen
import com.pearlink.app.ui.screens.scanner.QRScannerScreen
import com.pearlink.app.ui.screens.settings.SettingsScreen
import com.pearlink.app.ui.screens.splash.SplashScreen
import com.pearlink.app.ui.screens.terminal.TerminalScreen
import com.pearlink.app.ui.theme.PearLinkAnimations

object Routes {
    const val SPLASH = "splash"
    const val PERMISSIONS = "permissions"
    const val SCANNER = "scanner"
    const val CONNECTION = "connection"
    const val HOME = "home"
    const val SETTINGS = "settings"
    const val TERMINAL = "terminal"
}

@Composable
fun PearNavGraph() {
    val navController = rememberNavController()
    val duration = PearLinkAnimations.SCREEN_TRANSITION_DURATION

    NavHost(
        navController = navController,
        startDestination = Routes.SPLASH,
        enterTransition = {
            fadeIn(tween(duration)) + slideInHorizontally(tween(duration)) { it / 4 }
        },
        exitTransition = {
            fadeOut(tween(duration)) + slideOutHorizontally(tween(duration)) { -it / 4 }
        },
        popEnterTransition = {
            fadeIn(tween(duration)) + slideInHorizontally(tween(duration)) { -it / 4 }
        },
        popExitTransition = {
            fadeOut(tween(duration)) + slideOutHorizontally(tween(duration)) { it / 4 }
        }
    ) {
        composable(Routes.SPLASH) {
            SplashScreen(
                onNavigateToPermissions = {
                    navController.navigate(Routes.PERMISSIONS) {
                        popUpTo(Routes.SPLASH) { inclusive = true }
                    }
                },
                onNavigateToHome = {
                    navController.navigate(Routes.HOME) {
                        popUpTo(Routes.SPLASH) { inclusive = true }
                    }
                }
            )
        }
        composable(Routes.PERMISSIONS) {
            PermissionsScreen(
                onComplete = {
                    navController.navigate(Routes.SCANNER) {
                        popUpTo(Routes.PERMISSIONS) { inclusive = true }
                    }
                }
            )
        }
        composable(Routes.SCANNER) {
            QRScannerScreen(
                onPairingStarted = {
                    navController.navigate(Routes.CONNECTION) {
                        popUpTo(Routes.SCANNER) { inclusive = true }
                    }
                }
            )
        }
        composable(Routes.CONNECTION) {
            ConnectionScreen(
                onConnected = {
                    navController.navigate(Routes.HOME) {
                        popUpTo(Routes.CONNECTION) { inclusive = true }
                    }
                }
            )
        }
        composable(Routes.HOME) {
            HomeScreen(
                onNavigateToSettings = {
                    navController.navigate(Routes.SETTINGS)
                },
                onNavigateToTerminal = {
                    navController.navigate(Routes.TERMINAL)
                }
            )
        }
        composable(Routes.SETTINGS) {
            SettingsScreen(
                onBack = { navController.popBackStack() },
                onUnlink = {
                    navController.navigate(Routes.SPLASH) {
                        popUpTo(0) { inclusive = true }
                    }
                }
            )
        }
        composable(Routes.TERMINAL) {
            TerminalScreen(
                onBack = { navController.popBackStack() }
            )
        }
    }
}
