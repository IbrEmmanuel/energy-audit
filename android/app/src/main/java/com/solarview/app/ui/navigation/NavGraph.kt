package com.solarview.app.ui.navigation

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.solarview.app.data.model.DashboardData
import com.solarview.app.data.repository.SolarRepository
import com.solarview.app.ui.screens.AnalyticsScreen
import com.solarview.app.ui.screens.DashboardScreen
import com.solarview.app.ui.screens.WelcomeScreen
import com.solarview.app.ui.theme.OffWhite
import com.solarview.app.ui.theme.OlivePrimary

object Routes {
    const val WELCOME = "welcome"
    const val DASHBOARD = "dashboard"
    const val ANALYTICS = "analytics"
}

@Composable
fun SolarNavGraph(
    repository: SolarRepository = remember { SolarRepository() }
) {
    val navController = rememberNavController()
    var dashboardData by remember { mutableStateOf<DashboardData?>(null) }
    var loading by remember { mutableStateOf(true) }
    var selectedTab by remember { mutableIntStateOf(0) }

    LaunchedEffect(Unit) {
        dashboardData = repository.getDashboard()
        loading = false
    }

    if (loading || dashboardData == null) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(OffWhite),
            contentAlignment = Alignment.Center
        ) {
            CircularProgressIndicator(color = OlivePrimary)
        }
        return
    }

    val data = dashboardData!!

    NavHost(navController = navController, startDestination = Routes.WELCOME) {
        composable(Routes.WELCOME) {
            WelcomeScreen(
                onSkip = {
                    navController.navigate(Routes.DASHBOARD) {
                        popUpTo(Routes.WELCOME) { inclusive = true }
                    }
                },
                onContinue = {
                    navController.navigate(Routes.DASHBOARD) {
                        popUpTo(Routes.WELCOME) { inclusive = true }
                    }
                }
            )
        }
        composable(Routes.DASHBOARD) {
            DashboardScreen(
                data = data,
                selectedTab = selectedTab,
                onTabSelected = { index ->
                    selectedTab = index
                    if (index == 1) {
                        navController.navigate(Routes.ANALYTICS)
                    }
                },
                onOpenAnalytics = {
                    selectedTab = 1
                    navController.navigate(Routes.ANALYTICS)
                }
            )
        }
        composable(Routes.ANALYTICS) {
            AnalyticsScreen(
                data = data,
                onBack = {
                    selectedTab = 0
                    navController.popBackStack()
                }
            )
        }
    }
}
