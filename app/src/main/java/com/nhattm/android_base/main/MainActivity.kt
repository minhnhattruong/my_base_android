package com.nhattm.android_base.main

import androidx.activity.viewModels
import androidx.navigation.NavController
import androidx.navigation.fragment.NavHostFragment
import com.nhattm.android_base.R
import com.nhattm.android_base.base.ui.BaseActivity
import com.nhattm.android_base.databinding.ActivityMainBinding
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : BaseActivity<ActivityMainBinding>(ActivityMainBinding::inflate) {

    private val mainViewModel: MainViewModel by viewModels()

    override fun initViews() {
        setNavigationStartDestination(R.id.loginFragment)
    }

    private fun findNavController(): NavController? {
        val navHostFragment =
            supportFragmentManager.findFragmentById(R.id.nav_host_fragment) as? NavHostFragment
        return navHostFragment?.navController
    }

    private fun setNavigationStartDestination(startDestinationId: Int) {
        val navController = findNavController() ?: return
        val navGraph = navController.navInflater.inflate(R.navigation.main_nav_graph)
        navGraph.setStartDestination(startDestinationId)
        navController.setGraph(navGraph, intent.extras)
    }
}