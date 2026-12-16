package com.example.a6304240078_uas_mobile.ui.products

import android.content.res.ColorStateList
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.content.ContextCompat
import coil.load
import com.example.a6304240078_uas_mobile.R
import com.example.a6304240078_uas_mobile.data.api.ApiConfig
import com.example.a6304240078_uas_mobile.data.model.SeminarItem
import com.example.a6304240078_uas_mobile.databinding.BottomSheetSeminarDetailBinding
import com.example.a6304240078_uas_mobile.ui.common.MotionUtils
import com.google.android.material.bottomsheet.BottomSheetDialogFragment

class SeminarDetailBottomSheet : BottomSheetDialogFragment() {

    private var _binding: BottomSheetSeminarDetailBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = BottomSheetSeminarDetailBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val args = requireArguments()
        val title = args.getString(ARG_TITLE).orEmpty()
        val code = args.getString(ARG_CODE).orEmpty()
        val category = args.getString(ARG_CATEGORY).orEmpty()
        val status = args.getString(ARG_STATUS).orEmpty()
        val speaker = args.getString(ARG_SPEAKER).orEmpty()
        val organizer = args.getString(ARG_ORGANIZER).orEmpty()
        val date = args.getString(ARG_DATE).orEmpty()
        val location = args.getString(ARG_LOCATION).orEmpty()
        val description = args.getString(ARG_DESCRIPTION).orEmpty()
        val bannerUrl = args.getString(ARG_BANNER_URL)
        val quota = args.getInt(ARG_QUOTA, 0)
        val remaining = args.getInt(ARG_REMAINING, 0)
        val registered = args.getInt(ARG_REGISTERED, 0)

        binding.tvDetailCode.text = code
        binding.tvDetailCategory.text = category.ifBlank { "Seminar" }
        binding.tvDetailTitle.text = title
        binding.tvDetailOrganizer.text = organizer
        binding.tvDetailSpeaker.text = speaker
        binding.tvDetailDate.text = date
        binding.tvDetailLocation.text = location
        binding.tvDetailDescription.text = description
        binding.tvDetailQuota.text = getString(R.string.products_quota_format, remaining, quota)
        binding.tvDetailRegistered.text = getString(R.string.products_registered_format, registered)

        val (labelRes, bgColorRes, textColorRes) = when (status.uppercase()) {
            "OPEN" -> Triple(R.string.status_open, R.color.status_open_bg, R.color.status_open_text)
            "SCHEDULED" -> Triple(R.string.status_scheduled, R.color.status_scheduled_bg, R.color.status_scheduled_text)
            else -> Triple(R.string.status_active, R.color.status_closed_bg, R.color.status_closed_text)
        }
        binding.tvDetailStatus.text = getString(labelRes)
        binding.tvDetailStatus.backgroundTintList =
            ColorStateList.valueOf(ContextCompat.getColor(requireContext(), bgColorRes))
        binding.tvDetailStatus.setTextColor(ContextCompat.getColor(requireContext(), textColorRes))

        binding.ivDetailBanner.load(bannerUrl, ApiConfig.getImageLoader(requireContext())) {
            placeholder(R.drawable.bg_banner_placeholder)
            error(R.drawable.bg_banner_placeholder)
            fallback(R.drawable.bg_banner_placeholder)
            crossfade(250)
        }

        val percent = if (quota > 0) ((registered * 100f) / quota).toInt().coerceIn(4, 100) else 0
        binding.progressDetailQuota.progress = 0
        binding.progressDetailQuota.post {
            _binding?.progressDetailQuota?.setProgressCompat(
                percent,
                !MotionUtils.isReducedMotion(requireContext())
            )
        }

        binding.btnDetailClose.setOnClickListener { dismiss() }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }

    companion object {
        private const val ARG_TITLE = "arg_title"
        private const val ARG_CODE = "arg_code"
        private const val ARG_CATEGORY = "arg_category"
        private const val ARG_STATUS = "arg_status"
        private const val ARG_SPEAKER = "arg_speaker"
        private const val ARG_ORGANIZER = "arg_organizer"
        private const val ARG_DATE = "arg_date"
        private const val ARG_LOCATION = "arg_location"
        private const val ARG_DESCRIPTION = "arg_description"
        private const val ARG_BANNER_URL = "arg_banner_url"
        private const val ARG_QUOTA = "arg_quota"
        private const val ARG_REMAINING = "arg_remaining"
        private const val ARG_REGISTERED = "arg_registered"

        fun newInstance(item: SeminarItem): SeminarDetailBottomSheet {
            return SeminarDetailBottomSheet().apply {
                arguments = Bundle().apply {
                    putString(ARG_TITLE, item.title)
                    putString(ARG_CODE, item.code)
                    putString(ARG_CATEGORY, item.category)
                    putString(ARG_STATUS, item.status)
                    putString(ARG_SPEAKER, item.speaker)
                    putString(ARG_ORGANIZER, item.organizer)
                    putString(ARG_DATE, item.eventDate)
                    putString(ARG_LOCATION, item.location)
                    putString(ARG_DESCRIPTION, item.description)
                    putString(ARG_BANNER_URL, item.fullBannerUrl())
                    putInt(ARG_QUOTA, item.quota)
                    putInt(ARG_REMAINING, item.remainingQuota)
                    putInt(ARG_REGISTERED, item.registeredCount)
                }
            }
        }
    }
}
