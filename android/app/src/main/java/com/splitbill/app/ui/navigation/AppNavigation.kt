package com.splitbill.app.ui.navigation

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Group
import androidx.compose.material.icons.rounded.History
import androidx.compose.material.icons.rounded.Home
import androidx.compose.material.icons.rounded.QrCodeScanner
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.navigation.NavDestination
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.splitbill.app.ui.components.GradientBackground
import com.splitbill.app.ui.screens.auth.AuthScreen
import com.splitbill.app.ui.screens.groups.GroupsScreen
import com.splitbill.app.ui.screens.history.HistoryScreen
import com.splitbill.app.ui.screens.home.HomeScreen
import com.splitbill.app.ui.screens.receipt.ReceiptCaptureScreen
import com.splitbill.app.ui.screens.split.SplitScreen

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AppNavigation() {
    val navController = rememberNavController()

    val destinations = listOf(
        BottomDestination(
            route = "home",
            label = "Home",
            icon = Icons.Rounded.Home
        ),
        BottomDestination(
            route = "groups",
            label = "Groups",
            icon = Icons.Rounded.Group
        ),
        BottomDestination(
            route = "history",
            label = "History",
            icon = Icons.Rounded.History
        )
    )

    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentDestination = navBackStackEntry?.destination
    val showBottomBar = shouldShowBottomBar(currentDestination, destinations.map { it.route })

    GradientBackground {
        Scaffold(
            containerColor = Color.Transparent,
            bottomBar = {
                if (showBottomBar) {
                    NavigationBar(
                        containerColor = MaterialTheme.colorScheme.surface.copy(alpha = 0.7f),
                        contentColor = MaterialTheme.colorScheme.onSurface
                    ) {
                        destinations.forEach { destination ->
                            val selected =
                                currentDestination.isRouteSelected(destination.route)
                            NavigationBarItem(
                                selected = selected,
                                onClick = {
                                    if (!selected) {
                                        navController.navigate(destination.route) {
                                            popUpTo("home") { inclusive = false }
                                            launchSingleTop = true
                                        }
                                    }
                                },
                                icon = {
                                    androidx.compose.material3.Icon(
                                        imageVector = destination.icon,
                                        contentDescription = destination.label
                                    )
                                },
                                label = {
                                    Text(
                                        text = destination.label,
                                        style = MaterialTheme.typography.labelLarge,
                                        fontWeight = if (selected) FontWeight.Bold else FontWeight.Medium
                                    )
                                },
                                colors = NavigationBarItemDefaults.colors(
                                    selectedIconColor = MaterialTheme.colorScheme.primary,
                                    selectedTextColor = MaterialTheme.colorScheme.primary,
                                    indicatorColor = MaterialTheme.colorScheme.primary.copy(alpha = 0.12f),
                                    unselectedIconColor = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f),
                                    unselectedTextColor = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
                                )
                            )
                        }
                    }
                }
            }
        ) { padding ->
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding),
                contentAlignment = Alignment.TopCenter
            ) {
                NavHost(
                    navController = navController,
                    startDestination = "home"
                ) {
                    composable("home") {
                        HomeScreen(
                            onCaptureReceipt = { navController.navigate("receipt") },
                            onCreateGroup = { navController.navigate("groups") },
                            onSeeHistory = { navController.navigate("history") }
                        )
                    }
                    composable("receipt") {
                        ReceiptCaptureScreen(
                            onNavigateBack = { navController.popBackStack() },
                            onReceiptProcessed = { receiptId ->
                                navController.navigate("split/$receiptId")
                            }
                        )
                    }
                    composable("split/{receiptId}") { backStackEntry ->
                        val receiptId = backStackEntry.arguments?.getString("receiptId") ?: ""
                        SplitScreen(
                            receiptId = receiptId,
                            onNavigateBack = { navController.popBackStack() }
                        )
                    }
                    composable("groups") {
                        GroupsScreen()
                    }
                    composable("history") {
                        HistoryScreen()
                    }
                    composable("auth") {
                        AuthScreen(
                            onAuthSuccess = {
                                navController.navigate("home") {
                                    popUpTo("auth") { inclusive = true }
                                }
                            }
                        )
                    }
                }
            }
        }
    }
}

private data class BottomDestination(
    val route: String,
    val label: String,
    val icon: androidx.compose.ui.graphics.vector.ImageVector
)

private fun NavDestination?.isRouteSelected(route: String): Boolean {
    if (this == null) return false
    return hierarchy.any { it.route == route }
}

private fun shouldShowBottomBar(
    destination: NavDestination?,
    topLevelRoutes: List<String>
): Boolean {
    if (destination == null) return true
    return destination.hierarchy.any { hierarchyDestination ->
        hierarchyDestination.route in topLevelRoutes
    }
}

