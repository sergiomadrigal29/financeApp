package com.sm.financeapp.data.local

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey


@Entity(tableName = "usuarios")
data class UserEntity(
    @PrimaryKey(autoGenerate = true) val idUser: Long = 0,
    @ColumnInfo(name="nombre_completo") val fullName: String,
    @ColumnInfo(name="correo", index = true) val email: String,
    @ColumnInfo(name="password_hash") val passwordHash: String,
    @ColumnInfo(name="creado_en") val createdAt: String
)
