package com.virasat.namma.ui.passport

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.virasat.namma.data.model.HeritageSite
import com.virasat.namma.databinding.ItemPassportBinding
import java.util.Locale

class PassportAdapter : ListAdapter<HeritageSite, PassportAdapter.PassportViewHolder>(HeritageSiteDiffCallback()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): PassportViewHolder {
        val binding = ItemPassportBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return PassportViewHolder(binding)
    }

    override fun onBindViewHolder(holder: PassportViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    class PassportViewHolder(private val binding: ItemPassportBinding) : RecyclerView.ViewHolder(binding.root) {
        fun bind(site: HeritageSite) {
            val isKannada = Locale.getDefault().language == "kn"
            binding.passportSiteName.text = if (isKannada) site.nameKn else site.nameEn
            Glide.with(binding.passportSiteImage).load(site.imageUrl).into(binding.passportSiteImage)
        }
    }

    class HeritageSiteDiffCallback : DiffUtil.ItemCallback<HeritageSite>() {
        override fun areItemsTheSame(oldItem: HeritageSite, newItem: HeritageSite): Boolean {
            return oldItem.id == newItem.id
        }

        override fun areContentsTheSame(oldItem: HeritageSite, newItem: HeritageSite): Boolean {
            return oldItem == newItem
        }
    }
}
