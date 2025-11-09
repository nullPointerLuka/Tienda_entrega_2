package com.example.tienda.ui.fragments

import android.app.Activity
import android.app.AlertDialog
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.provider.MediaStore
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.*
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import com.bumptech.glide.Glide
import com.example.tienda.AuthActivity
import com.example.tienda.R
import com.example.tienda.data.local.AppDatabase
import com.example.tienda.utils.SessionManager
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.io.File
import java.io.FileOutputStream

class ProfileFragment : Fragment() {

    private val PICK_IMAGE_REQUEST = 1001
    private var selectedImageUri: Uri? = null

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        val view = inflater.inflate(R.layout.fragment_profile, container, false)

        val btnLogout = view.findViewById<Button>(R.id.btnLogout)
        val tvProfileName = view.findViewById<TextView>(R.id.tvProfileName)
        val tvProfileEmail = view.findViewById<TextView>(R.id.tvProfileEmail)
        val imgProfile = view.findViewById<ImageView>(R.id.imgProfile)

        val context = requireContext()
        val userDao = AppDatabase.getInstance(context).userDao()
        val userEmail = SessionManager.getUserEmail(context)


        lifecycleScope.launch {
            val user = userEmail?.let { userDao.findByEmail(it) }
            if (user != null) {
                tvProfileName.text = user.nombres
                tvProfileEmail.text = user.email
                Glide.with(this@ProfileFragment)
                    .load(user.imagePath ?: R.drawable.user_avatar)
                    .placeholder(R.drawable.user_avatar)
                    .into(imgProfile)
            }
        }


        val editAction = {
            val dialogView = LayoutInflater.from(context).inflate(R.layout.dialog_edit_profile, null)
            val etName = dialogView.findViewById<EditText>(R.id.etName)
            val etImageUrl = dialogView.findViewById<EditText>(R.id.etImageUrl)
            val btnSelectImage = dialogView.findViewById<Button>(R.id.btnSelectImage)
            val tvImageSelected = dialogView.findViewById<TextView>(R.id.tvImageSelected)

            btnSelectImage.setOnClickListener {
                val intent = Intent(Intent.ACTION_PICK, MediaStore.Images.Media.EXTERNAL_CONTENT_URI)
                startActivityForResult(intent, PICK_IMAGE_REQUEST)
            }

            AlertDialog.Builder(context)
                .setTitle("Editar perfil")
                .setView(dialogView)
                .setPositiveButton("Guardar") { _, _ ->
                    lifecycleScope.launch {
                        val user = userEmail?.let { userDao.findByEmail(it) }
                        if (user != null) {
                            var imagePath = user.imagePath


                            selectedImageUri?.let { uri ->
                                imagePath = saveImageToInternalStorage(uri)
                            }


                            val imageUrl = etImageUrl.text.toString().trim()
                            if (imageUrl.isNotEmpty()) {
                                imagePath = imageUrl
                            }

                            val updatedUser = user.copy(
                                nombres = etName.text.toString().ifEmpty { user.nombres },
                                imagePath = imagePath
                            )

                            userDao.updateUser(updatedUser)


                            tvProfileName.text = updatedUser.nombres
                            Glide.with(this@ProfileFragment)
                                .load(updatedUser.imagePath ?: R.drawable.user_avatar)
                                .placeholder(R.drawable.user_avatar)
                                .into(imgProfile)

                            Toast.makeText(context, "Perfil actualizado", Toast.LENGTH_SHORT).show()
                            selectedImageUri = null
                        }
                    }
                }
                .setNegativeButton("Cancelar", null)
                .show()
        }


        imgProfile.setOnClickListener { editAction() }
        tvProfileName.setOnClickListener { editAction() }


        btnLogout.setOnClickListener {
            SessionManager.clearSession(context)
            Toast.makeText(context, "Sesión cerrada", Toast.LENGTH_SHORT).show()
            val intent = Intent(context, AuthActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
            startActivity(intent)
        }

        return view
    }


    private suspend fun saveImageToInternalStorage(uri: Uri): String? = withContext(Dispatchers.IO) {
        val context = requireContext()
        val inputStream = context.contentResolver.openInputStream(uri) ?: return@withContext null
        val file = File(context.filesDir, "profile_${System.currentTimeMillis()}.jpg")
        val outputStream = FileOutputStream(file)
        inputStream.copyTo(outputStream)
        inputStream.close()
        outputStream.close()
        return@withContext file.absolutePath
    }


    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)
        if (requestCode == PICK_IMAGE_REQUEST && resultCode == Activity.RESULT_OK) {
            selectedImageUri = data?.data
            selectedImageUri?.let {
                Toast.makeText(requireContext(), "Imagen seleccionada correctamente", Toast.LENGTH_SHORT).show()
            }
        }
    }
}
