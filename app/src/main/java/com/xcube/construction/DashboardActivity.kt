package com.xcube.construction

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.navigation.findNavController
import androidx.navigation.fragment.NavHostFragment
import com.google.android.material.bottomnavigation.BottomNavigationView
import com.xcube.construction.databinding.ActivityDashboardBinding

class DashboardActivity : AppCompatActivity() {
    private lateinit var binding: ActivityDashboardBinding
    private lateinit var bottom_navigation: BottomNavigationView
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityDashboardBinding.inflate(layoutInflater)
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        bootStrapInit()

    }


    private fun bootStrapInit() {
        initializeView()
        setBottomNavigation()
    }

    private fun initializeView() {

        binding.apply {
            bottom_navigation = bottomNavigation

        }
    }

    fun setBottomNavigation() {
        val navHostFragment = supportFragmentManager
            .findFragmentById(R.id.nav_host_fragment) as NavHostFragment
        val nav_controller = navHostFragment.navController

        bottom_navigation.setOnItemSelectedListener { menuItem ->
            when (menuItem.itemId) {
                R.id.nav_profile -> {
                    nav_controller.navigate(R.id.navigation_setting)
                    true
                }
                R.id.nav_home -> {
                    nav_controller.navigate(R.id.nav_home)
                    true
                }
                R.id.nav_category -> {
                    nav_controller.navigate(R.id.navigation_category)
                    true
                }
                R.id.nav_chat -> {
                    nav_controller.navigate(R.id.navigation_chat)
                    true
                }

                else -> false
            }
        }


    }

    override fun onBackPressed() {
        super.onBackPressed()
    }
}