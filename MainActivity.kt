package com.janaushadhi.finder

import android.Manifest
import android.os.Build
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.core.app.ActivityCompat
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.janaushadhi.finder.data.local.AppDatabase
import com.janaushadhi.finder.ui.screens.*
import com.janaushadhi.finder.ui.viewmodels.RefillsViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            ActivityCompat.requestPermissions(this, arrayOf(Manifest.permission.POST_NOTIFICATIONS), 1001)
        }
        setContent {
            val database = remember { AppDatabase.getDatabase(applicationContext) }
            val refillsViewModel = remember {
                RefillsViewModel(database.medicineDao(), database.reminderDao(), applicationContext)
            }

            MaterialTheme(
                colorScheme = lightColorScheme(
                    primary = Color(0xFF00478D),
                    secondary = Color(0xFF006D33),
                    primaryContainer = Color(0xFFDCEBFA),
                    secondaryContainer = Color(0xFFDFF4E8),
                    background = Color(0xFFF6F8FB),
                    surface = Color.White
                ),
                shapes = Shapes(
                    extraSmall = RoundedCornerShape(4.dp),
                    small = RoundedCornerShape(8.dp),
                    medium = RoundedCornerShape(8.dp),
                    large = RoundedCornerShape(8.dp),
                    extraLarge = RoundedCornerShape(8.dp)
                )
            ) {
                Surface(color = MaterialTheme.colorScheme.background) {
                    AppNavigation(refillsViewModel)
                }
            }
        }
    }
}

@Composable
fun AppNavigation(refillsViewModel: RefillsViewModel) {
    val navController = rememberNavController()
    val items = listOf(
        NavItem("Search", "Search", Icons.Filled.Search),
        NavItem("Stores", "Stores", Icons.Filled.LocationOn),
        NavItem("Refills", "Refills", Icons.Filled.Notifications),
        NavItem("Profile", "Profile", Icons.Filled.Person)
    )

    Scaffold(
        bottomBar = {
            NavigationBar(containerColor = Color.White) {
                val navBackStackEntry by navController.currentBackStackEntryAsState()
                val currentRoute = navBackStackEntry?.destination?.route
                items.forEach { item ->
                    NavigationBarItem(
                        icon = { Icon(item.icon, contentDescription = item.label) },
                        label = { Text(item.label) },
                        selected = currentRoute == item.route,
                        onClick = {
                            navController.navigate(item.route) {
                                popUpTo(navController.graph.startDestinationId) { saveState = true }
                                launchSingleTop = true
                                restoreState = true
                            }
                        }
                    )
                }
            }
        }
    ) { innerPadding ->
        NavHost(navController, startDestination = "Search", Modifier.padding(innerPadding).statusBarsPadding()) {
            composable("Search") {
                SearchScreen(
                    refillsViewModel = refillsViewModel,
                    onFindStores = { navController.navigate("Stores") }
                )
            }
            composable("Stores") { StoresScreen() }
            composable("Refills") { RefillsScreen(viewModel = refillsViewModel) }
            composable("Profile") { ProfileScreen(viewModel = refillsViewModel) }
        }
    }
}

private data class NavItem(
    val route: String,
    val label: String,
    val icon: androidx.compose.ui.graphics.vector.ImageVector
)
