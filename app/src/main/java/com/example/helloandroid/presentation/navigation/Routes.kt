package com.example.helloandroid.presentation.navigation

sealed class Routes(val route: String) {
    // Onboarding flow
    data object Welcome : Routes("welcome")
    data object SelectAntenna : Routes("select_antenna")
    data object CreateAccount : Routes("create_account")
    data object DNIVerification : Routes("dni_verification")
    data object FaceRegistration : Routes("face_registration")
    data object OnboardingComplete : Routes("onboarding_complete")

    // Main app
    data object Home : Routes("home")

    // Critical operations
    data object NFCVerification : Routes("nfc_verification")
    data object FaceVerification : Routes("face_verification")
}
