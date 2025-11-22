package com.sm.financeapp.data.local.DataBase

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import com.sm.financeapp.data.local.CategoryEntity
import com.sm.financeapp.data.local.DAO.CategoryDao
import com.sm.financeapp.data.local.DAO.TransaccionDao
import com.sm.financeapp.data.local.DAO.UserDao
import com.sm.financeapp.data.local.TransaccionesEntity
import com.sm.financeapp.data.local.UserEntity
import com.sm.financeapp.data.local.Converters

@Database(entities = [UserEntity::class, CategoryEntity::class, TransaccionesEntity::class], version = 1)
@TypeConverters(Converters::class)
abstract class Databases: RoomDatabase() {
    abstract fun userDao(): UserDao
    abstract fun categoryDao(): CategoryDao
    abstract fun transaccionesDao(): TransaccionDao
}