package com.example.helloandroid.domain.repository

import com.example.helloandroid.domain.model.User

interface AuthRepository {
    suspend fun registerUser(user: User): Result<Unit>
    suspend fun getUser(userId: String): Result<User?>
    suspend fun getCurrentUser(): Result<User?>
    suspend fun logout(): Result<Unit>
}
