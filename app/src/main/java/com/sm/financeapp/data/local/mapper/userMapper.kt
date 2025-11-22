package com.sm.financeapp.data.local.mapper

import com.sm.financeapp.data.local.UserEntity
import com.sm.financeapp.dominio.model.User

fun UserEntity.toDomain() = User(
    idUser = idUser.toString(),
    fullName = fullName,
    email = email
)