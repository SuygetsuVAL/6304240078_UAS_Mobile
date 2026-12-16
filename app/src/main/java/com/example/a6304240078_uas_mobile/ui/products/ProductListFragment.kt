package com.example.a6304240078_uas_mobile.ui.products

import android.animation.ObjectAnimator
import android.animation.ValueAnimator
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.view.isVisible
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.a6304240078_uas_mobile.R
import com.example.a6304240078_uas_mobile.data.api.ApiConfig
import com.example.a6304240078_uas_mobile.data.model.SeminarItem
import com.example.a6304240078_uas_mobile.databinding.FragmentProductListBinding
import com.example.a6304240078_uas_mobile.ui.common.MotionUtils
import kotlinx.coroutines.launch

class ProductListFragment : Fragment() {

    private var _binding: FragmentProductListBinding? = null
    private val binding get() = _binding!!

    private var skeletonPulseAnimator: ObjectAnimator? = null

    private val adapter = ProductAdapter { seminar ->
        showSeminarDetail(seminar)
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentProductListBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.rvProducts.layoutManager = LinearLayoutManager(requireContext())
        binding.rvProducts.adapter = adapter

        binding.swipeRefresh.setColorSchemeResources(R.color.primary_navy, R.color.accent_signal)
        binding.swipeRefresh.setOnRefreshListener {
            loadProducts(isPullToRefresh = true)
        }

        binding.btnRetry.setOnClickListener {
            loadProducts(isPullToRefresh = false)
        }

        loadProducts(isPullToRefresh = false)
    }

    private fun startSkeletonPulse() {
        binding.layoutLoading.isVisible = true
        if (MotionUtils.isReducedMotion(requireContext())) {
            binding.layoutLoading.alpha = 1f
            return
        }
        skeletonPulseAnimator?.cancel()
        skeletonPulseAnimator = ObjectAnimator.ofFloat(binding.layoutLoading, View.ALPHA, 1f, 0.48f).apply {
            duration = 850L
            repeatMode = ValueAnimator.REVERSE
            repeatCount = ValueAnimator.INFINITE
            start()
        }
    }

    private fun stopSkeletonPulse() {
        skeletonPulseAnimator?.cancel()
        skeletonPulseAnimator = null
        binding.layoutLoading.alpha = 1f
        binding.layoutLoading.isVisible = false
    }

    private fun loadProducts(isPullToRefresh: Boolean) {
        if (!isPullToRefresh) {
            startSkeletonPulse()
            binding.layoutError.isVisible = false
            binding.rvProducts.isVisible = false
        }

        viewLifecycleOwner.lifecycleScope.launch {
            try {
                val response = ApiConfig.seminarApiService.getSeminars()
                val items = response.seminars
                stopSkeletonPulse()
                binding.swipeRefresh.isRefreshing = false

                if (items.isEmpty()) {
                    binding.tvCountBadge.isVisible = false
                    binding.rvProducts.isVisible = false
                    binding.layoutError.isVisible = true
                    binding.tvErrorTitle.text = getString(R.string.products_header_title)
                    binding.tvErrorMessage.text = getString(R.string.products_empty)
                } else {
                    binding.layoutError.isVisible = false
                    binding.rvProducts.isVisible = true
                    binding.tvCountBadge.isVisible = true
                    binding.tvCountBadge.text = getString(R.string.products_count_format, items.size)
                    adapter.resetAnimationState()
                    adapter.submitList(items)
                }
            } catch (e: Exception) {
                stopSkeletonPulse()
                binding.swipeRefresh.isRefreshing = false
                binding.tvCountBadge.isVisible = false
                binding.rvProducts.isVisible = false
                binding.layoutError.isVisible = true
                binding.tvErrorTitle.text = getString(R.string.products_error_title)
                binding.tvErrorMessage.text = e.localizedMessage
                    ?: "Pastikan koneksi internet aktif dan server QRious sedang berjalan."
            }
        }
    }

    private fun showSeminarDetail(item: SeminarItem) {
        if (childFragmentManager.findFragmentByTag(TAG_DETAIL_SHEET) != null) return
        SeminarDetailBottomSheet.newInstance(item)
            .show(childFragmentManager, TAG_DETAIL_SHEET)
    }

    override fun onDestroyView() {
        stopSkeletonPulse()
        super.onDestroyView()
        _binding = null
    }

    companion object {
        private const val TAG_DETAIL_SHEET = "seminar_detail_sheet"
    }
}
