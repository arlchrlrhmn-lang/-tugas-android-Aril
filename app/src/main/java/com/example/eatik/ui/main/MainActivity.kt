package com.example.eatik.ui.main

import android.os.Bundle
import android.widget.ImageView
import androidx.appcompat.app.AppCompatActivity
import androidx.navigation.NavController
import androidx.navigation.fragment.NavHostFragment
import androidx.navigation.ui.AppBarConfiguration
import androidx.navigation.ui.navigateUp
import androidx.navigation.ui.setupActionBarWithNavController
import androidx.navigation.ui.setupWithNavController
import com.bumptech.glide.Glide
import com.example.eatik.R
import com.example.eatik.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var navController: NavController
    private lateinit var appBarConfiguration: AppBarConfiguration

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val navHostFragment = supportFragmentManager.findFragmentById(R.id.nav_host_fragment) as NavHostFragment
        navController = navHostFragment.navController

        setSupportActionBar(binding.toolbar)

        // Hanya masukkan halaman yang benar-benar UTAMA (tanpa tombol back)
        // Di sini kita hanya masukkan homeFragment.
        // Sisanya (addMenu, profile, dll) akan otomatis menampilkan tombol Back (tanda panah).
        appBarConfiguration = AppBarConfiguration(
            setOf(
                R.id.homeFragment,
                R.id.nav_all_menu // Jika ingin 'Semua Menu' juga tanpa tombol back
            ),
            binding.drawerLayout
        )

        setupActionBarWithNavController(navController, appBarConfiguration)
        binding.navigationView.setupWithNavController(navController)
        binding.bottomNav.setupWithNavController(navController)

        loadDrawerHeaderImage()
    }

    override fun onSupportNavigateUp(): Boolean {
        return navController.navigateUp(appBarConfiguration) || super.onSupportNavigateUp()
    }

    private fun loadDrawerHeaderImage() {
        val header = binding.navigationView.getHeaderView(0)
        val imageview = header.findViewById<ImageView>(R.id.iv_header)

        Glide.with(this)
            .load("https://i.pinimg.com/736x/15/e2/1b/15e21b76d56429b51427b7607da55481.jpg")
            .into(imageview)
    }
}