package com.example.a6304240078_uas_mobile

import android.os.Bundle
import androidx.activity.SystemBarStyle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.fragment.app.Fragment
import com.example.a6304240078_uas_mobile.databinding.ActivityMainBinding
import com.example.a6304240078_uas_mobile.ui.common.MotionUtils
import com.example.a6304240078_uas_mobile.ui.products.ProductListFragment
import com.example.a6304240078_uas_mobile.ui.profile.DeveloperProfileFragment

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private var activeTabId: Int = R.id.nav_products

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge(
            statusBarStyle = SystemBarStyle.light(
                android.graphics.Color.TRANSPARENT,
                android.graphics.Color.TRANSPARENT
            )
        )
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(binding.main) { view, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            view.setPadding(systemBars.left, systemBars.top, systemBars.right, 0)
            insets
        }

        activeTabId = savedInstanceState?.getInt(KEY_ACTIVE_TAB) ?: R.id.nav_products

        if (savedInstanceState == null) {
            val productsFragment = ProductListFragment()
            val profileFragment = DeveloperProfileFragment()
            supportFragmentManager.beginTransaction()
                .add(R.id.fragmentContainer, profileFragment, TAG_PROFILE)
                .hide(profileFragment)
                .add(R.id.fragmentContainer, productsFragment, TAG_PRODUCTS)
                .commit()
        } else {
            showFragmentForTab(activeTabId, animate = false)
        }

        binding.bottomNavigation.selectedItemId = activeTabId
        binding.bottomNavigation.setOnItemSelectedListener { item ->
            if (item.itemId != activeTabId) {
                val previousTabId = activeTabId
                activeTabId = item.itemId
                showFragmentForTab(activeTabId, animate = true, fromTabId = previousTabId)
            }
            true
        }
    }

    private fun showFragmentForTab(
        tabId: Int,
        animate: Boolean,
        fromTabId: Int = activeTabId
    ) {
        val productsFragment = supportFragmentManager.findFragmentByTag(TAG_PRODUCTS)
        val profileFragment = supportFragmentManager.findFragmentByTag(TAG_PROFILE)

        val target: Fragment?
        val other: Fragment?
        if (tabId == R.id.nav_products) {
            target = productsFragment
            other = profileFragment
        } else {
            target = profileFragment
            other = productsFragment
        }

        val transaction = supportFragmentManager.beginTransaction()
        if (animate && !MotionUtils.isReducedMotion(this)) {
            val movingForward = (fromTabId == R.id.nav_products && tabId == R.id.nav_profile)
            if (movingForward) {
                transaction.setCustomAnimations(R.anim.slide_in_right, R.anim.slide_out_left)
            } else {
                transaction.setCustomAnimations(R.anim.slide_in_left, R.anim.slide_out_right)
            }
        }

        if (other != null) transaction.hide(other)
        if (target != null) transaction.show(target)
        transaction.commit()

        if (animate && tabId == R.id.nav_profile && profileFragment is DeveloperProfileFragment) {
            profileFragment.playEntranceAnimation()
        }
    }

    override fun onSaveInstanceState(outState: Bundle) {
        super.onSaveInstanceState(outState)
        outState.putInt(KEY_ACTIVE_TAB, activeTabId)
    }

    companion object {
        private const val TAG_PRODUCTS = "tab_products"
        private const val TAG_PROFILE = "tab_profile"
        private const val KEY_ACTIVE_TAB = "key_active_tab"
    }
}
