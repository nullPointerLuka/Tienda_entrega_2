package com.example.tienda.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "users")
data class UserEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val nombres: String,
    val apellidos: String,
    val tipoDocumento: String,
    val numeroDocumento: String,
    val telefono: String,
    val email: String,
    val password: String,
    val role: String = "cliente",
    val imagePath: String? = null
)
