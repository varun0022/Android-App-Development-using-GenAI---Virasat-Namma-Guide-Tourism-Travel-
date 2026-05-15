package com.virasat.namma.ui.discovery

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.virasat.namma.data.model.HeritageSite
import com.virasat.namma.databinding.ItemSiteBinding
import java.util.Locale

class SiteAdapter(private val onSiteClick: (HeritageSite) -> Unit) :
    ListAdapter<Pair<HeritageSite, Double>, SiteAdapter.SiteViewHolder>(SiteDiffCallback()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): SiteViewHolder {
        val binding = ItemSiteBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return SiteViewHolder(binding)
    }

    override fun onBindViewHolder(holder: SiteViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    inner class SiteViewHolder(private val binding: ItemSiteBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(pair: Pair<HeritageSite, Double>) {
            val site = pair.first
            val distance = pair.second
            val isKannada = Locale.getDefault().language == "kn"
            
            binding.siteName.text = if (isKannada) site.nameKn else site.nameEn
            binding.siteDescription.text = if (isKannada) site.descriptionKn else site.descriptionEn
            
            // Format distance to 1 decimal place
            val distanceText = String.format(Locale.getDefault(), "%.1f km", distance)
            binding.siteDistance.text = distanceText
            binding.siteDistance.visibility = View.VISIBLE

            Glide.with(binding.siteImage)
                .load(site.imageUrl)
                .into(binding.siteImage)

            binding.visitedChip.visibility = if (site.isVisited) View.VISIBLE else View.GONE

            binding.root.setOnClickListener { onSiteClick(site) }
        }
    }

    class SiteDiffCallback : DiffUtil.ItemCallback<Pair<HeritageSite, Double>>() {
        override fun areItemsTheSame(oldItem: Pair<HeritageSite, Double>, newItem: Pair<HeritageSite, Double>): Boolean {
            return oldItem.first.id == newItem.first.id
        }

        override fun areContentsTheSame(oldItem: Pair<HeritageSite, Double>, newItem: Pair<HeritageSite, Double>): Boolean {
            return oldItem == newItem
        }
    }
}
