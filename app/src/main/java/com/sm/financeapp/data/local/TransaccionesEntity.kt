package com.sm.financeapp.data.local

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey
import androidx.room.ForeignKey
import androidx.room.Index
import java.time.LocalDate

@Entity(
    tableName = "transacciones",
    foreignKeys=[
        ForeignKey(entity = UserEntity::class, parentColumns = ["idUser"], childColumns = ["user_id"], onDelete = ForeignKey.CASCADE),
        ForeignKey(entity = CategoryEntity::class, parentColumns = ["idCategory"], childColumns = ["category_id"], onDelete = ForeignKey.SET_NULL)
    ],
    indices = [Index("user_id"), Index("category_id")]
)
data class TransaccionesEntity (
    @PrimaryKey(autoGenerate = true) val idTransaction: Long = 0,
    @ColumnInfo(name = "user_id") val userId: Long,
    @ColumnInfo(name = "category_id") val categoryId: Long,
    val amount: Double,
    val date: LocalDate, // ISO date "YYYY-MM-DD"
    val description: String? = null,
    val recurring: Boolean, // 0 false, 1 true
    val period: String // "YYYY-MM"
)