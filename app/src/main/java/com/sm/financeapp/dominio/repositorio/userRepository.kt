package com.sm.financeapp.dominio.repositorio
import com.sm.financeapp.dominio.model.User

interface userRepository {
    suspend fun getUserByEmail(email: String): User?
    suspend fun createUser(fullName: String, email: String, passwordHash: String): Long
    suspend fun authenticate(emailOrUser: String, password: String): User?
}