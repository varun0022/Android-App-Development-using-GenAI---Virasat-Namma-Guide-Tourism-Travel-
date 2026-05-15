package com.virasat.namma.ui.passport

import android.os.Bundle
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.virasat.namma.databinding.ActivityPassportBinding
import com.virasat.namma.viewmodel.HeritageViewModel
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch

@AndroidEntryPoint
class PassportActivity : AppCompatActivity() {

    private lateinit var binding: ActivityPassportBinding
    private val viewModel: HeritageViewModel by viewModels()
    private lateinit var adapter: PassportAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityPassportBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupRecyclerView()
        observeVisitedSites()

        binding.toolbar.setNavigationOnClickListener { finish() }
    }

    private fun setupRecyclerView() {
        adapter = PassportAdapter()
        binding.passportRecyclerView.adapter = adapter
    }

    private fun observeVisitedSites() {
        lifecycleScope.launch {
            viewModel.visitedSites.collectLatest { sites ->
                adapter.submitList(sites)
            }
        }
    }
}
