package com.example.tienda.ui.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.tienda.R
import com.example.tienda.data.local.AppDatabase
import com.example.tienda.data.local.HistoryEntity
import com.example.tienda.data.local.HistoryRepository
import com.example.tienda.ui.adapters.HistoryAdapter
import com.example.tienda.ui.viewmodels.HistoryViewModel
import com.example.tienda.ui.viewmodels.HistoryViewModelFactory
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch

class HistoryFragment : Fragment() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var adapter: HistoryAdapter
    private lateinit var viewModel: HistoryViewModel

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        val view = inflater.inflate(R.layout.fragment_history, container, false)
        recyclerView = view.findViewById(R.id.recyclerHistory)


        recyclerView.layoutManager = LinearLayoutManager(requireContext())
        adapter = HistoryAdapter(emptyList())
        recyclerView.adapter = adapter


        val dao = AppDatabase.getInstance(requireContext()).historyDao()
        val repository = HistoryRepository(dao)
        val factory = HistoryViewModelFactory(repository)
        viewModel = ViewModelProvider(this, factory)[HistoryViewModel::class.java]


        viewLifecycleOwner.lifecycleScope.launch {
            viewModel.historyList.collectLatest { items ->
                adapter.updateData(items)
            }
        }

        return view
    }
}
