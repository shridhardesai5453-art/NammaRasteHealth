package com.nammaraste.health.ui.roads

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.nammaraste.health.data.model.Road
import com.nammaraste.health.databinding.ItemRoadBinding
import com.nammaraste.health.utils.Utils

class RoadAdapter(
    private val onRoadClick: (Road) -> Unit
) : ListAdapter<Road, RoadAdapter.RoadViewHolder>(DiffCallback()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RoadViewHolder {
        val binding = ItemRoadBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return RoadViewHolder(binding)
    }

    override fun onBindViewHolder(holder: RoadViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    inner class RoadViewHolder(
        private val binding: ItemRoadBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(road: Road) {
            binding.tvRoadName.text = road.roadName
            binding.tvVillageTaluka.text = "${road.villageName}, ${road.taluka}"
            binding.tvHealthScore.text = road.healthScore.toString()
            binding.progressHealth.progress = road.healthScore
            binding.tvHealthLabel.text = Utils.getHealthLabel(road.healthScore)
            binding.tvRoadLength.text = "${road.lengthKm} km"

            val color = Utils.getHealthColor(road.healthScore)
            binding.tvHealthScore.setTextColor(color)
            binding.progressHealth.progressTintList =
                android.content.res.ColorStateList.valueOf(color)
            binding.tvHealthLabel.setTextColor(color)

            if (Utils.isWarrantyExpired(road.warrantyExpiryDate)) {
                binding.tvWarrantyStatus.text = "Warranty Expired"
                binding.tvWarrantyStatus.setTextColor(
                    binding.root.context.getColor(com.nammaraste.health.R.color.red_primary)
                )
                binding.tvWarrantyStatus.setBackgroundColor(
                    binding.root.context.getColor(com.nammaraste.health.R.color.red_light)
                )
            } else {
                binding.tvWarrantyStatus.text = "Warranty Valid"
                binding.tvWarrantyStatus.setTextColor(
                    binding.root.context.getColor(com.nammaraste.health.R.color.blue_primary)
                )
                binding.tvWarrantyStatus.setBackgroundColor(
                    binding.root.context.getColor(com.nammaraste.health.R.color.blue_light)
                )
            }

            binding.root.setOnClickListener { onRoadClick(road) }
        }
    }

    class DiffCallback : DiffUtil.ItemCallback<Road>() {
        override fun areItemsTheSame(oldItem: Road, newItem: Road) = oldItem.id == newItem.id
        override fun areContentsTheSame(oldItem: Road, newItem: Road) = oldItem == newItem
    }
}