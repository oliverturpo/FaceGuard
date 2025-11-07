package com.example.helloandroid.domain.model

enum class SecurityLevel {
    NORMAL,      // Login diario, lectura
    CRITICAL,    // Activar servicio, pagos
    RECOVERY     // Recuperar cuenta, nuevo dispositivo
}
