package com.example.tienda.ui.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText
import androidx.appcompat.app.AlertDialog
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.tienda.R
import com.example.tienda.data.local.AppDatabase
import com.example.tienda.data.local.ProductEntity
import com.example.tienda.data.local.ProductRepository
import com.example.tienda.ui.adapters.AdminProductAdapter
import com.example.tienda.ui.viewmodels.ShopViewModel

class AdminFragment : Fragment() {

    private lateinit var viewModel: ShopViewModel
    private lateinit var adapter: AdminProductAdapter

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        val view = inflater.inflate(R.layout.fragment_admin, container, false)

        val dao = AppDatabase.getInstance(requireContext()).productDao()
        val repo = ProductRepository(dao)
        viewModel = ShopViewModel(repo)

        adapter = AdminProductAdapter(
            products = emptyList(),
            onEditClick = { product -> showEditDialog(product) },
            onDeleteClick = { product -> viewModel.deleteProduct(product) }
        )

        val rv = view.findViewById<RecyclerView>(R.id.rvProductsAdmin)
        rv.layoutManager = LinearLayoutManager(requireContext())
        rv.adapter = adapter

        viewModel.products.observe(viewLifecycleOwner) { products ->
            adapter.updateData(products)
        }

        val btnAdd = view.findViewById<Button>(R.id.btnAddProduct)
        btnAdd.setOnClickListener { showAddDialog() }

        return view
    }

    private fun showAddDialog() {
        val dialogView = LayoutInflater.from(requireContext())
            .inflate(R.layout.dialog_add_product, null)

        val etName = dialogView.findViewById<EditText>(R.id.etProductName)
        val etPrice = dialogView.findViewById<EditText>(R.id.etProductPrice)
        val etImage = dialogView.findViewById<EditText>(R.id.etProductImage)

        AlertDialog.Builder(requireContext())
            .setTitle("Agregar producto")
            .setView(dialogView)
            .setPositiveButton("Guardar") { _, _ ->
                val name = etName.text.toString()
                val price = etPrice.text.toString().toDoubleOrNull() ?: 0.0
                val imageUrl = etImage.text.toString()

                if (name.isNotBlank() && imageUrl.isNotBlank()) {
                    viewModel.addProduct(name, price, imageUrl)
                }
            }
            .setNegativeButton("Cancelar", null)
            .show()
    }

    private fun showEditDialog(product: ProductEntity) {
        val dialogView = LayoutInflater.from(requireContext())
            .inflate(R.layout.dialog_add_product, null)

        val etName = dialogView.findViewById<EditText>(R.id.etProductName)
        val etPrice = dialogView.findViewById<EditText>(R.id.etProductPrice)
        val etImage = dialogView.findViewById<EditText>(R.id.etProductImage)

        etName.setText(product.name)
        etPrice.setText(product.price.toString())
        etImage.setText(product.imageUrl)

        AlertDialog.Builder(requireContext())
            .setTitle("Editar producto")
            .setView(dialogView)
            .setPositiveButton("Actualizar") { _, _ ->
                val updated = product.copy(
                    name = etName.text.toString(),
                    price = etPrice.text.toString().toDoubleOrNull() ?: 0.0,
                    imageUrl = etImage.text.toString()
                )
                viewModel.updateProduct(updated)
            }
            .setNegativeButton("Cancelar", null)
            .show()
    }
}
