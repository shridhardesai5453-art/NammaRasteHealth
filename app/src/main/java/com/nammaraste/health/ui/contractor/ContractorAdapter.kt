package com.nammaraste.health.ui.contractor

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.nammaraste.health.data.model.Contractor
import com.nammaraste.health.databinding.ItemContractorBinding

class ContractorAdapter : ListAdapter<Contractor, ContractorAdapter.ContractorViewHolder>(DiffCallback()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ContractorViewHolder {
        val binding = ItemContractorBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return ContractorViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ContractorViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    inner class ContractorViewHolder(
        private val binding: ItemContractorBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(contractor: Contractor) {
            val initials = contractor.name.split(" ")
                .mapNotNull { it.firstOrNull()?.toString() }
                .take(2).joinToString("")
            binding.tvContractorInitials.text = initials
            binding.tvContractorName.text = contractor.name
            binding.tvCompanyName.text = contractor.companyName
            binding.tvPhone.text = contractor.phone
            binding.tvRoadsBuilt.text = contractor.totalRoadsBuilt.toString()
            binding.tvLicense.text = contractor.licenseNumber
            binding.ratingBar.rating = contractor.rating
        }
    }

    class DiffCallback : DiffUtil.ItemCallback<Contractor>() {
        override fun areItemsTheSame(oldItem: Contractor, newItem: Contractor) = oldItem.id == newItem.id
        override fun areContentsTheSame(oldItem: Contractor, newItem: Contractor) = oldItem == newItem
    }
}