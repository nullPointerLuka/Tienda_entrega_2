package com.example.tienda.ui.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.tienda.data.local.UserDao
import com.example.tienda.data.local.UserEntity
import kotlinx.coroutines.launch

class ProfileViewModel(private val userDao: UserDao) : ViewModel() {

    fun updateUserProfile(updatedUser: UserEntity) {
        viewModelScope.launch {
            userDao.updateUser(updatedUser)
        }
    }
}
