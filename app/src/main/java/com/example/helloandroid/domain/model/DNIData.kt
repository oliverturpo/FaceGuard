package com.example.helloandroid.domain.model

data class DNIData(
    val documentNumber: String,
    val name: String,
    val lastName: String,
    val dateOfBirth: String,
    val expiryDate: String,
    val photoBase64: String?,
    val isValid: Boolean
)
