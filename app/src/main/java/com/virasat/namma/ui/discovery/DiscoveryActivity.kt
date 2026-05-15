package com.virasat.namma.ui.discovery

import android.content.Intent
import android.os.Bundle
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.virasat.namma.databinding.ActivityDiscoveryBinding
import com.virasat.namma.ui.detail.SiteDetailActivity
import com.virasat.namma.ui.passport.PassportActivity
import com.virasat.namma.viewmodel.HeritageViewModel
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch

@AndroidEntryPoint
class DiscoveryActivity : AppCompatActivity() {

    private lateinit var binding: ActivityDiscoveryBinding
    private val viewModel: HeritageViewModel by viewModels()
    private lateinit var adapter: SiteAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityDiscoveryBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupRecyclerView()
        observeSites()

        binding.fabPassport.setOnClickListener {
            startActivity(Intent(this, PassportActivity::class.java))
        }
    }

    private fun setupRecyclerView() {
        adapter = SiteAdapter { site ->
            val intent = Intent(this, SiteDetailActivity::class.java).apply {
                putExtra("EXTRA_SITE", site)
            }
            startActivity(intent)
        }
        binding.sitesRecyclerView.adapter = adapter
    }

    private fun observeSites() {
        lifecycleScope.launch {
            viewModel.filteredSites.collectLatest { sitesWithDistance ->
                adapter.submitList(sitesWithDistance)
            }
        }
    }
}
