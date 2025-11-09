package com.example.tienda.ui.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageButton
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.tienda.R
import com.example.tienda.data.local.AppDatabase
import com.example.tienda.data.local.ProductRepository
import com.example.tienda.data.local.ProductEntity
import com.example.tienda.ui.adapters.ProductAdapter
import com.example.tienda.ui.viewmodels.CartViewModel
import com.example.tienda.ui.viewmodels.ShopViewModel
import com.example.tienda.ui.viewmodels.ShopViewModelFactory

class ShopFragment : Fragment() {

    private lateinit var recyclerProducts: RecyclerView
    private val cartViewModel: CartViewModel by activityViewModels()
    private lateinit var shopViewModel: ShopViewModel
    private lateinit var adapter: ProductAdapter

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_shop, container, false)

        recyclerProducts = view.findViewById(R.id.recyclerProducts)
        recyclerProducts.layoutManager = GridLayoutManager(requireContext(), 2)


        val dao = AppDatabase.getInstance(requireContext()).productDao()
        val repository = ProductRepository(dao)
        val factory = ShopViewModelFactory(repository)
        shopViewModel = ViewModelProvider(this, factory)[ShopViewModel::class.java]


        adapter = ProductAdapter(emptyList()) { product ->
            cartViewModel.addToCart(product)
            Toast.makeText(requireContext(), "${product.name} agregado al carrito", Toast.LENGTH_SHORT).show()
        }
        recyclerProducts.adapter = adapter


        shopViewModel.products.observe(viewLifecycleOwner) { list ->
            adapter.updateProducts(list)
        }


        view.findViewById<ImageButton>(R.id.btnCart).setOnClickListener {
            parentFragmentManager.beginTransaction()
                .replace(R.id.mainFragmentContainer, CartFragment())
                .addToBackStack(null)
                .commit()
        }

        return view
    }
}
