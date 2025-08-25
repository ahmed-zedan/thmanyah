package com.thmanyah

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.thmanyah.features.dashboard.presentation.search.SearchScreen
import com.thmanyah.features.dashboard.presentation.search.SearchScreenRoute
import com.thmanyah.features.dashboard.presentation.dashboard.DashboardScreen
import com.thmanyah.features.dashboard.presentation.dashboard.DashboardScreenRoute
import com.thmanyah.ui.theme.ThmanyahTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ThmanyahTheme {
                ThmanyahAppNavHost(modifier = Modifier.fillMaxSize())
            }
        }
    }
}

@Composable
fun ThmanyahAppNavHost(modifier: Modifier) {
    val navController = rememberNavController()
    NavHost(navController, startDestination = DashboardScreenRoute, modifier = modifier) {
        composable<DashboardScreenRoute> {
            DashboardScreen(
                onSearch = { navController.navigate(SearchScreenRoute) },
            )
        }

        composable<SearchScreenRoute> {
            SearchScreen(
                onBack = { navController.popBackStack() }
            )
        }
    }
}
