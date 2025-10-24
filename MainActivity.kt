package com.example.olddragondatabase

import android.app.Application
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.List
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.olddragondatabase.data.database.PersonagemViewModel
import com.example.olddragondatabase.ui.character_creation.CharacterCreationScreen
import com.example.olddragondatabase.ui.theme.OldDragonDatabaseTheme
import com.example.olddragondatabase.ui.character_creation.CharacterCreationViewModel
import com.example.olddragondatabase.ui.character_creation.CharacterListScreen

object AppRoutes {
    const val LIST = "list"
    const val CREATE = "create"
}
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            OldDragonDatabaseTheme {
                val creationViewModel: CharacterCreationViewModel = viewModel()
                val application = LocalContext.current.applicationContext as Application
                val personagemViewModel: PersonagemViewModel = viewModel(
                    factory = PersonagemViewModel.PersonagemViewModelFactory(application)
                )

                val navController = rememberNavController()

                Scaffold(
                    bottomBar = {
                        NavigationBar {
                            val navBackStackEntry by navController.currentBackStackEntryAsState()
                            val currentDestination = navBackStackEntry?.destination

                            NavigationBarItem(
                                icon = { Icon(Icons.Filled.List, contentDescription = "Listar Personagens") },
                                label = { Text("Listar") },
                                selected = currentDestination?.hierarchy?.any { it.route == AppRoutes.LIST } == true,
                                onClick = {
                                    navController.navigate(AppRoutes.LIST) {
                                        popUpTo(navController.graph.findStartDestination().id) {
                                            saveState = true
                                        }
                                        launchSingleTop = true
                                        restoreState = true
                                    }
                                }
                            )

                            NavigationBarItem(
                                icon = { Icon(Icons.Filled.Add, contentDescription = "Criar Personagem") },
                                label = { Text("Criar") },
                                selected = currentDestination?.hierarchy?.any { it.route == AppRoutes.CREATE } == true,
                                onClick = {
                                    navController.navigate(AppRoutes.CREATE) {
                                        popUpTo(navController.graph.findStartDestination().id) {
                                            saveState = true
                                        }
                                        launchSingleTop = true
                                        restoreState = true
                                    }
                                }
                            )
                        }
                    }
                ) { innerPadding ->
                    NavHost(
                        navController = navController,
                        startDestination = AppRoutes.LIST, // Começa pela lista
                        modifier = Modifier.padding(innerPadding)
                    ) {
                        composable(AppRoutes.LIST) {
                            CharacterListScreen(pvm = personagemViewModel)
                        }


                        composable(AppRoutes.CREATE) {
                            CharacterCreationScreen(
                                vm = creationViewModel,
                                pvm = personagemViewModel
                            )
                        }
                    }
                }
            }
        }
    }
}