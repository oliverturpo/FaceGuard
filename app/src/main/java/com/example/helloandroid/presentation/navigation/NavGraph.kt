package com.example.helloandroid.presentation.navigation

import androidx.compose.runtime.*
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.helloandroid.presentation.home.HomeScreen
import com.example.helloandroid.presentation.onboarding.*
import com.example.helloandroid.presentation.verification.NFCVerificationScreen

@Composable
fun NavGraph(
    navController: NavHostController
) {
    // Estado compartido del onboarding
    var selectedAntenna by remember { mutableStateOf<AntennaType?>(null) }
    var userName by remember { mutableStateOf("") }
    var userEmail by remember { mutableStateOf("") }

    NavHost(
        navController = navController,
        startDestination = Routes.Welcome.route
    ) {
        // ONBOARDING FLOW
        composable(Routes.Welcome.route) {
            WelcomeScreen(
                onContinue = {
                    navController.navigate(Routes.SelectAntenna.route)
                }
            )
        }

        composable(Routes.SelectAntenna.route) {
            SelectAntennaScreen(
                onAntennaSelected = { antenna ->
                    selectedAntenna = antenna
                    navController.navigate(Routes.CreateAccount.route)
                },
                onBack = {
                    navController.popBackStack()
                }
            )
        }

        composable(Routes.CreateAccount.route) {
            CreateAccountScreen(
                antennaName = selectedAntenna?.name ?: "",
                onContinue = { name, email, _ ->
                    userName = name
                    userEmail = email
                    navController.navigate(Routes.DNIVerification.route)
                },
                onBack = {
                    navController.popBackStack()
                }
            )
        }

        composable(Routes.DNIVerification.route) {
            DNIVerificationScreen(
                onVerificationComplete = {
                    navController.navigate(Routes.Home.route) {
                        // Limpiar el back stack (no puede volver al onboarding)
                        popUpTo(Routes.Welcome.route) {
                            inclusive = true
                        }
                    }
                },
                onBack = {
                    navController.popBackStack()
                }
            )
        }

        // MAIN APP
        composable(Routes.Home.route) {
            HomeScreen(
                onActivateProduct = {
                    navController.navigate(Routes.NFCVerification.route)
                }
            )
        }

        composable(Routes.NFCVerification.route) {
            NFCVerificationScreen(
                onVerificationSuccess = {
                    navController.popBackStack()
                    // TODO: Navegar a pantalla de éxito
                },
                onCancel = {
                    navController.popBackStack()
                }
            )
        }
    }
}
