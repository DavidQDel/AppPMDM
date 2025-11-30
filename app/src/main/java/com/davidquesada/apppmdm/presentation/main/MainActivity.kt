package com.davidquesada.apppmdm.presentation.main

import android.os.Bundle
import android.view.Menu
import android.view.MenuItem
import androidx.appcompat.app.AppCompatActivity
import androidx.drawerlayout.widget.DrawerLayout
import androidx.navigation.findNavController
import androidx.navigation.ui.AppBarConfiguration
import androidx.navigation.ui.navigateUp
import androidx.navigation.ui.setupActionBarWithNavController
import androidx.navigation.ui.setupWithNavController
import com.davidquesada.apppmdm.R
import com.davidquesada.apppmdm.databinding.ActivityMainBinding
import com.davidquesada.apppmdm.databinding.NavHeaderMainBinding
import com.google.android.material.navigation.NavigationView

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var appBarConfiguration: AppBarConfiguration

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setSupportActionBar(binding.appBarMain.toolbar)

        setupNavigation()
        setupDrawerHeader()
    }

    private fun setupNavigation() {
        val drawerLayout: DrawerLayout = binding.drawerLayout
        val navView: NavigationView = binding.navView
        val navController = findNavController(R.id.nav_host_fragment_content_main)

        // Configurar qué destinations muestran el hamburger icon vs back arrow
        appBarConfiguration = AppBarConfiguration(
                setOf(
                        R.id.nav_crud,
                        R.id.nav_contact,
                        R.id.nav_location
                ),
                drawerLayout
        )

        setupActionBarWithNavController(navController, appBarConfiguration)
        navView.setupWithNavController(navController)

        // Configurar BottomNavigation
        binding.appBarMain.bottomNav.setupWithNavController(navController)
    }

    private fun setupDrawerHeader() {
        val headerBinding = NavHeaderMainBinding.bind(binding.navView.getHeaderView(0))

        // Por ahora datos estáticos, en enero conectare con Firebase
        headerBinding.tvUserName.text = "Usuario"
        headerBinding.tvUserEmail.text = "usuario@ejemplo.com"
    }

    override fun onCreateOptionsMenu(menu: Menu): Boolean {
        menuInflater.inflate(R.menu.main, menu)
        return true
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        when (item.itemId) {
            R.id.action_settings -> {
                // Aquí irá la configuración en el futuro
                return true
            }
        }
        return super.onOptionsItemSelected(item)
    }

    override fun onSupportNavigateUp(): Boolean {
        val navController = findNavController(R.id.nav_host_fragment_content_main)
        return navController.navigateUp(appBarConfiguration) || super.onSupportNavigateUp()
    }
}