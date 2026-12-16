package com.example.a6304240078_uas_mobile.ui.products

import android.content.res.ColorStateList
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import coil.load
import com.example.a6304240078_uas_mobile.R
import com.example.a6304240078_uas_mobile.data.api.ApiConfig
import com.example.a6304240078_uas_mobile.data.model.SeminarItem
import com.example.a6304240078_uas_mobile.databinding.ItemProductBinding
import com.example.a6304240078_uas_mobile.ui.common.MotionUtils

class ProductAdapter(
    private val onItemClick: (SeminarItem) -> Unit
) : ListAdapter<SeminarItem, ProductAdapter.ProductViewHolder>(DiffCallback) {

    private var lastAnimatedPosition = -1

    fun resetAnimationState() {
        lastAnimatedPosition = -1
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ProductViewHolder {
        val binding = ItemProductBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return ProductViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ProductViewHolder, position: Int) {
        holder.bind(getItem(position))
        if (position > lastAnimatedPosition) {
            MotionUtils.animateStaggeredEntrance(holder.itemView, position)
            lastAnimatedPosition = position
        }
    }

    inner class ProductViewHolder(
        private val binding: ItemProductBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        init {
            MotionUtils.attachPressFeedback(binding.root)
        }

        fun bind(item: SeminarItem) {
            val context = binding.root.context
            binding.tvCode.text = item.code
            binding.tvOrganizer.text = item.organizer
            binding.tvTitle.text = item.title
            binding.tvDescription.text = item.description
            binding.tvCategory.text = item.category.ifBlank { "Seminar" }
            binding.tvSpeaker.text = item.speaker
            binding.tvDate.text = item.eventDate
            binding.tvLocation.text = item.location
            binding.tvQuota.text = context.getString(
                R.string.products_quota_format,
                item.remainingQuota,
                item.quota
            )
            binding.tvRegistered.text = context.getString(
                R.string.products_registered_format,
                item.registeredCount
            )

            // Occupancy progress
            val percent = if (item.quota > 0) {
                ((item.registeredCount * 100f) / item.quota).toInt().coerceIn(4, 100)
            } else {
                0
            }
            binding.progressQuota.setProgressCompat(percent, !MotionUtils.isReducedMotion(context))

            // Sentence-case status pill
            val statusUpper = item.status.uppercase()
            val (labelRes, bgColorRes, textColorRes) = when (statusUpper) {
                "OPEN" -> Triple(R.string.status_open, R.color.status_open_bg, R.color.status_open_text)
                "SCHEDULED" -> Triple(R.string.status_scheduled, R.color.status_scheduled_bg, R.color.status_scheduled_text)
                else -> Triple(R.string.status_active, R.color.status_closed_bg, R.color.status_closed_text)
            }
            binding.tvStatus.text = context.getString(labelRes)
            binding.tvStatus.backgroundTintList =
                ColorStateList.valueOf(ContextCompat.getColor(context, bgColorRes))
            binding.tvStatus.setTextColor(ContextCompat.getColor(context, textColorRes))

            // Load banner image with shared OkHttpClient
            val bannerUrl = item.fullBannerUrl()
            binding.ivBanner.load(bannerUrl, ApiConfig.getImageLoader(context)) {
                placeholder(R.drawable.bg_banner_placeholder)
                error(R.drawable.bg_banner_placeholder)
                fallback(R.drawable.bg_banner_placeholder)
                crossfade(250)
            }

            binding.root.setOnClickListener { onItemClick(item) }
        }
    }

    companion object {
        private val DiffCallback = object : DiffUtil.ItemCallback<SeminarItem>() {
            override fun areItemsTheSame(oldItem: SeminarItem, newItem: SeminarItem): Boolean {
                return oldItem.id == newItem.id
            }

            override fun areContentsTheSame(oldItem: SeminarItem, newItem: SeminarItem): Boolean {
                return oldItem == newItem
            }
        }
    }
}
