package com.example.tienda.data

import com.example.tienda.data.local.UserDao
import com.example.tienda.data.local.UserEntity

class UserRepository(private val userDao: UserDao) {

    suspend fun insertUser(user: UserEntity) {
        userDao.insert(user)
    }

    suspend fun getUserByEmail(email: String): UserEntity? {
        return userDao.findByEmail(email)
    }

    suspend fun validateLogin(email: String, password: String): UserEntity? {
        return userDao.login(email, password)
    }

    suspend fun getAllUsers(): List<UserEntity> {
        return emptyList()
    }

    suspend fun deleteUser(user: UserEntity) {

    }

    suspend fun updateUser(user: UserEntity) {

    }
}
