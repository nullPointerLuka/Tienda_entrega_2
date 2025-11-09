package com.example.tienda.ui.viewmodels

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.tienda.data.local.AppDatabase
import com.example.tienda.data.local.UserEntity
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class AuthViewModel(application: Application) : AndroidViewModel(application) {

    private val userDao = AppDatabase.getInstance(application).userDao()

    // 🔹 Registrar nuevo usuario (recibiendo el objeto completo)
    fun registerUser(user: UserEntity, callback: (Boolean) -> Unit) {
        viewModelScope.launch(Dispatchers.IO) {
            try {
                val existingUser = userDao.findByEmail(user.email)
                if (existingUser != null) {
                    withContext(Dispatchers.Main) { callback(false) }
                    return@launch
                }

                userDao.insert(user)
                withContext(Dispatchers.Main) { callback(true) }

            } catch (e: Exception) {
                withContext(Dispatchers.Main) { callback(false) }
            }
        }
    }


    // 🔹 Iniciar sesión

    fun loginUser(email: String, password: String, callback: (UserEntity?) -> Unit) {
        viewModelScope.launch(Dispatchers.IO) {
            val user = userDao.login(email, password)
            withContext(Dispatchers.Main) {
                callback(user)
            }
        }
    }




    // 🔹 Obtener usuario por email (útil si luego quieres mostrar perfil o rol)
    fun getUserByEmail(email: String, callback: (UserEntity?) -> Unit) {
        viewModelScope.launch(Dispatchers.IO) {
            val user = userDao.findByEmail(email)
            withContext(Dispatchers.Main) {
                callback(user)
            }
        }
    }
}
