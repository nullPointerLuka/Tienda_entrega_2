package com.example.tienda.ui.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.tienda.R
import com.example.tienda.data.local.AppDatabase
import com.example.tienda.data.local.HistoryEntity
import com.example.tienda.ui.adapters.CartAdapter
import com.example.tienda.ui.viewmodels.CartViewModel
import com.example.tienda.ui.viewmodels.HistoryViewModel
import com.example.tienda.data.local.HistoryRepository
import com.example.tienda.ui.viewmodels.HistoryViewModelFactory
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.*

class CartFragment : Fragment() {

    private lateinit var rvCart: RecyclerView
    private lateinit var tvTotalAmount: TextView
    private lateinit var btnCheckout: Button
    private lateinit var adapter: CartAdapter

    private val cartViewModel: CartViewModel by activityViewModels()
    private lateinit var historyViewModel: HistoryViewModel

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        val view = inflater.inflate(R.layout.fragment_cart, container, false)

        rvCart = view.findViewById(R.id.rvCart)
        tvTotalAmount = view.findViewById(R.id.tvTotalAmount)
        btnCheckout = view.findViewById(R.id.btnCheckout)

        rvCart.layoutManager = LinearLayoutManager(requireContext())
        adapter = CartAdapter(emptyList()) { product ->
            cartViewModel.removeFromCart(product)
        }
        rvCart.adapter = adapter

        // Configurar ViewModel del historial
        val dao = AppDatabase.getInstance(requireContext()).historyDao()
        val repository = HistoryRepository(dao)
        val factory = HistoryViewModelFactory(repository)
        historyViewModel = ViewModelProvider(this, factory)[HistoryViewModel::class.java]


        cartViewModel.cartItems.observe(viewLifecycleOwner) { items ->
            adapter.updateData(items)
            tvTotalAmount.text = "$${"%.2f".format(cartViewModel.getTotal())}"
        }


        btnCheckout.setOnClickListener {
            val items = cartViewModel.cartItems.value ?: emptyList()
            if (items.isEmpty()) {
                Toast.makeText(requireContext(), "Tu carrito está vacío", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            lifecycleScope.launch {
                val dateFormat = SimpleDateFormat("dd/MM/yyyy HH:mm", Locale.getDefault())
                val estados = listOf("Procesando", "En camino", "Entregado")


                for (product in items) {
                    val estado = estados.random()
                    val historyItem = HistoryEntity(
                        imageUrl = product.imageUrl,
                        date = dateFormat.format(Date()),
                        price = product.price,
                        status = estado
                    )
                    historyViewModel.addHistory(historyItem)
                }


                cartViewModel.clearCart()
                Toast.makeText(requireContext(), "Compra realizada con éxito 🎉", Toast.LENGTH_SHORT).show()
            }
        }

        return view
    }
}
