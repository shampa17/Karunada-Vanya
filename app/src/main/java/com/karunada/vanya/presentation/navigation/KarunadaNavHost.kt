package com.karunada.vanya.presentation.navigation

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Add
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.Home
import androidx.compose.material.icons.rounded.MenuBook
import androidx.compose.material.icons.rounded.Notifications
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.res.stringResource
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.karunada.vanya.R
import com.karunada.vanya.presentation.screens.ai.AiHubScreen
import com.karunada.vanya.presentation.screens.alerts.AlertMapScreen
import com.karunada.vanya.presentation.screens.alerts.AlertsFeedScreen
import com.karunada.vanya.presentation.screens.alerts.PostAlertScreen
import com.karunada.vanya.presentation.screens.coexist.CoexistScreen
import com.karunada.vanya.presentation.screens.emergency.EmergencyScreen
import com.karunada.vanya.presentation.screens.forests.ForestsScreen
import com.karunada.vanya.presentation.screens.home.HomeScreen
import com.karunada.vanya.presentation.screens.quiz.QuizScreen
import com.karunada.vanya.presentation.screens.settings.SettingsScreen
import com.karunada.vanya.presentation.screens.SplashScreen
import com.karunada.vanya.presentation.screens.sounds.SoundsScreen
import com.karunada.vanya.presentation.screens.wiki.WikiScreen
@Composable
fun KarunadaNavHost() {
    val navController = rememberNavController()
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentDestination = navBackStackEntry?.destination

    val bottomRoutes = setOf(Routes.HOME, Routes.ALERTS, Routes.WIKI, Routes.AI)
    val showBottomBar = currentDestination?.route in bottomRoutes

    val fabRotation by animateFloatAsState(targetValue = if (showBottomBar) 1f else 0f, label = "fabPulse")

    Scaffold(
        floatingActionButton = {
            AnimatedVisibility(visible = currentDestination?.route != Routes.SPLASH) {
                FloatingActionButton(
                    onClick = { navController.navigate(Routes.POST_ALERT) },
                    modifier = Modifier.graphicsLayer {
                        rotationZ = fabRotation * 12f
                    },
                ) {
                    Icon(Icons.Rounded.Add, contentDescription = stringResource(id = R.string.cd_fab_post_alert))
                }
            }
        },
        bottomBar = {
            if (showBottomBar) {
                NavigationBar {
                    NavigationBarItem(
                        selected = currentDestination?.hierarchy?.any { it.route == Routes.HOME } == true,
                        onClick = {
                            navController.navigate(Routes.HOME) {
                                popUpTo(navController.graph.findStartDestination().id) {
                                    saveState = true
                                }
                                launchSingleTop = true
                                restoreState = true
                            }
                        },
                        icon = { Icon(Icons.Rounded.Home, contentDescription = stringResource(id = R.string.cd_nav_home)) },
                        label = { Text(stringResource(id = R.string.cd_nav_home)) },
                    )
                    NavigationBarItem(
                        selected = currentDestination?.hierarchy?.any { it.route == Routes.ALERTS } == true,
                        onClick = {
                            navController.navigate(Routes.ALERTS) {
                                popUpTo(navController.graph.findStartDestination().id) {
                                    saveState = true
                                }
                                launchSingleTop = true
                                restoreState = true
                            }
                        },
                        icon = {
                            Icon(
                                Icons.Rounded.Notifications,
                                contentDescription = stringResource(id = R.string.cd_nav_alerts),
                            )
                        },
                        label = { Text(stringResource(id = R.string.cd_nav_alerts)) },
                    )
                    NavigationBarItem(
                        selected = currentDestination?.hierarchy?.any { it.route == Routes.WIKI } == true,
                        onClick = {
                            navController.navigate(Routes.WIKI) {
                                popUpTo(navController.graph.findStartDestination().id) {
                                    saveState = true
                                }
                                launchSingleTop = true
                                restoreState = true
                            }
                        },
                        icon = { Icon(Icons.Rounded.MenuBook, contentDescription = stringResource(id = R.string.cd_nav_wiki)) },
                        label = { Text(stringResource(id = R.string.cd_nav_wiki)) },
                    )
                    NavigationBarItem(
                        selected = currentDestination?.hierarchy?.any { it.route == Routes.AI } == true,
                        onClick = {
                            navController.navigate(Routes.AI) {
                                popUpTo(navController.graph.findStartDestination().id) {
                                    saveState = true
                                }
                                launchSingleTop = true
                                restoreState = true
                            }
                        },
                        icon = { Icon(Icons.Rounded.AutoAwesome, contentDescription = stringResource(id = R.string.cd_nav_ai)) },
                        label = { Text(stringResource(id = R.string.cd_nav_ai)) },
                    )
                }
            }
        },
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = Routes.SPLASH,
            modifier = Modifier.padding(innerPadding),
        ) {
            composable(Routes.SPLASH) {
                SplashScreen(
                    onFinished = {
                        navController.navigate(Routes.HOME) {
                            popUpTo(Routes.SPLASH) { inclusive = true }
                        }
                    },
                )
            }
            composable(Routes.HOME) {
                HomeScreen(
                    onOpen = { route ->
                        navController.navigate(route)
                    },
                )
            }
            composable(Routes.WIKI) { WikiScreen() }
            composable(Routes.ALERTS) {
                AlertsFeedScreen(
                    onOpenMap = { navController.navigate(Routes.ALERT_MAP) },
                )
            }
            composable(Routes.POST_ALERT) {
                PostAlertScreen(navController = navController)
            }
            composable(Routes.ALERT_MAP) { AlertMapScreen() }
            composable(Routes.COEXIST) { CoexistScreen() }
            composable(Routes.SOUNDS) { SoundsScreen() }
            composable(Routes.EMERGENCY) { EmergencyScreen() }
            composable(Routes.FORESTS) { ForestsScreen() }
            composable(Routes.QUIZ) { QuizScreen() }
            composable(Routes.AI) { AiHubScreen() }
            composable(Routes.SETTINGS) { SettingsScreen() }
        }
    }
}
