package com.sm.financeapp.data.repositorio

import com.sm.financeapp.data.local.DAO.UserDao
import com.sm.financeapp.data.local.UserEntity
import com.sm.financeapp.data.local.mapper.toDomain
import com.sm.financeapp.dominio.model.User
import com.sm.financeapp.dominio.repositorio.userRepository
import java.time.Instant
import java.time.ZoneOffset

class RoomUserRepository (private val dao: UserDao) : userRepository {
    override suspend fun createUser(fullName: String, email: String, passwordHash: String): Long {
        val createdAt = Instant.now().atOffset(ZoneOffset.UTC).toString()
        val entity = UserEntity(
            fullName = fullName,
            email = email,
            passwordHash = passwordHash,
            createdAt = createdAt
        )
        return dao.insert(entity)
    }

    override suspend fun getUserByEmail(email: String): User? =
        dao.getByEmail(email)?.toDomain()

    // Nueva implementación de authenticate
    override suspend fun authenticate(emailOrUser: String, password: String): User? {
        // Primero intentar por correo
        val byEmail = dao.getByEmail(emailOrUser)
        if (byEmail != null) {
            // comparar la "passwordHash" con el password recibido. En producción usar hashing.
            if (byEmail.passwordHash == password) return byEmail.toDomain()
        }

        // Si no se encontró por email, intentar buscar por nombre completo (o username si existiera)
        // Su tabla no tiene campo separado para username; se puede intentar por fullName
        val byName = dao.getByName(emailOrUser)
        if (byName != null) {
            if (byName.passwordHash == password) return byName.toDomain()
        }

        return null
    }
}