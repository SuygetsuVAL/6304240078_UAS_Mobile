package com.example.a6304240078_uas_mobile.ui.profile

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.example.a6304240078_uas_mobile.R
import com.example.a6304240078_uas_mobile.databinding.FragmentDeveloperProfileBinding
import com.example.a6304240078_uas_mobile.ui.common.MotionUtils

class DeveloperProfileFragment : Fragment() {

    private var _binding: FragmentDeveloperProfileBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentDeveloperProfileBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.rowEmail.setOnClickListener {
            val email = getString(R.string.dev_email)
            val intent = Intent(Intent.ACTION_SENDTO, Uri.parse("mailto:$email"))
            runCatching { startActivity(intent) }
        }

        binding.rowPhone.setOnClickListener {
            val phone = getString(R.string.dev_phone)
            val intent = Intent(Intent.ACTION_DIAL, Uri.parse("tel:$phone"))
            runCatching { startActivity(intent) }
        }

        playEntranceAnimation()
    }

    fun playEntranceAnimation() {
        val b = _binding ?: return
        MotionUtils.animateStaggeredEntrance(b.cardHeroProfile, 0)
        MotionUtils.animateStaggeredEntrance(b.cardIdentity, 1)
        MotionUtils.animateStaggeredEntrance(b.cardAcademic, 2)
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
