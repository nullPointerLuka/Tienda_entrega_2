package com.example.tienda.ui.fragments

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import com.example.tienda.MainActivity
import com.example.tienda.R
import com.example.tienda.ui.viewmodels.AuthViewModel
import com.example.tienda.utils.SessionManager

class LoginFragment : Fragment() {

    private val authViewModel: AuthViewModel by viewModels()

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        return inflater.inflate(R.layout.fragment_login, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val emailInput = view.findViewById<EditText>(R.id.etEmail)
        val passwordInput = view.findViewById<EditText>(R.id.etPassword)
        val btnLogin = view.findViewById<Button>(R.id.btnLogin)

        btnLogin.setOnClickListener {
            val email = emailInput.text.toString().trim()
            val password = passwordInput.text.toString().trim()

            if (email.isEmpty() || password.isEmpty()) {
                Toast.makeText(requireContext(), "Completa todos los campos", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            authViewModel.loginUser(email, password) { user ->
                requireActivity().runOnUiThread {
                    if (user != null) {

                        SessionManager.saveSession(
                            context = requireContext(),
                            email = user.email,
                            role = user.role,
                            name = user.nombres
                        )


                        Toast.makeText(requireContext(), "Bienvenido ${user.nombres}", Toast.LENGTH_SHORT).show()


                        val intent = Intent(requireContext(), MainActivity::class.java).apply {
                            putExtra("USER_ROLE", user.role)
                        }
                        startActivity(intent)
                        requireActivity().finish()

                    } else {
                        Toast.makeText(
                            requireContext(),
                            "Correo o contraseña incorrectos",
                            Toast.LENGTH_SHORT
                        ).show()
                    }
                }
            }
        }
    }
}
