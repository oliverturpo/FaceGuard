package com.example.helloandroid.domain.model

data class User(
    val id: String,
    val email: String,
    val name: String,
    val dniNumber: String,
    val createdAt: Long
)
