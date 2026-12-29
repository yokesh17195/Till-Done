package com.till.ldone.navigation

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.till.ldone.presentation.welcome.WelcomeViewModel
import com.till.ldone.ui.welcome.WelcomeScreen

@Composable
fun AppNavHost(startRoute: String) {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = startRoute) {
        composable(Routes.WELCOME) {
            val viewModel: WelcomeViewModel = hiltViewModel()
            WelcomeScreen(
                onGetStarted = {
                    viewModel.onGetStarted {
                        navController.navigate(Routes.HOME) {
                            popUpTo(Routes.WELCOME) { inclusive = true }
                            launchSingleTop = true
                        }
                    }
                }
            )
        }
        composable(Routes.HOME) {
            Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                Text("Home")
            }
        }
    }
}