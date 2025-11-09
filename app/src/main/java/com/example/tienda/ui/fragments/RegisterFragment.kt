package com.example.tienda.ui.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.*
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import com.example.tienda.R
import com.example.tienda.data.local.UserEntity
import com.example.tienda.ui.viewmodels.AuthViewModel

class RegisterFragment : Fragment() {

    private val authViewModel: AuthViewModel by viewModels()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_register, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val nombres = view.findViewById<EditText>(R.id.etFirstName)
        val apellidos = view.findViewById<EditText>(R.id.etLastName)
        val tipoDoc = view.findViewById<Spinner>(R.id.spinnerDocumentType)
        val numDoc = view.findViewById<EditText>(R.id.etDocumentNumber)
        val telefono = view.findViewById<EditText>(R.id.etPhone)
        val email = view.findViewById<EditText>(R.id.etEmail)
        val password = view.findViewById<EditText>(R.id.etPassword)
        val confirmPassword = view.findViewById<EditText>(R.id.etConfirmPassword)
        val btnRegister = view.findViewById<Button>(R.id.btnRegister)

        ArrayAdapter.createFromResource(
            requireContext(),
            R.array.document_types,
            android.R.layout.simple_spinner_item
        ).also { adapter ->
            adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
            tipoDoc.adapter = adapter
        }

        btnRegister.setOnClickListener {
            val pass1 = password.text.toString()
            val pass2 = confirmPassword.text.toString()

            if (pass1 != pass2) {
                Toast.makeText(requireContext(), "Las contraseñas no coinciden", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val user = UserEntity(
                nombres = nombres.text.toString(),
                apellidos = apellidos.text.toString(),
                tipoDocumento = tipoDoc.selectedItem.toString(),
                numeroDocumento = numDoc.text.toString(),
                telefono = telefono.text.toString(),
                email = email.text.toString(),
                password = pass1
            )

            authViewModel.registerUser(user) { success ->
                requireActivity().runOnUiThread {
                    if (success) {
                        Toast.makeText(requireContext(), "Registro exitoso", Toast.LENGTH_SHORT).show()
                        parentFragmentManager.beginTransaction()
                            .replace(R.id.authFragmentContainer, WelcomeFragment())
                            .commit()


                    } else {
                        Toast.makeText(requireContext(), "El correo ya está registrado", Toast.LENGTH_SHORT).show()
                    }
                }
            }
        }
    }
}
