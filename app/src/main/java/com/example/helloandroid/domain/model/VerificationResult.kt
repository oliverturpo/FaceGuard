package com.example.helloandroid.domain.model

sealed class VerificationResult {
    data object Success : VerificationResult()
    data class Failed(val reason: String) : VerificationResult()
    data class Error(val message: String) : VerificationResult()
}
