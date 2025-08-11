package com.example.contador

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.*
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.contador.ui.theme.ContadorTheme

class MainActivity : ComponentActivity() {
    private lateinit var dataStoreManager: DataStoreManager

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        dataStoreManager = DataStoreManager(applicationContext)

        enableEdgeToEdge()
        setContent {
            ContadorTheme {
                val navController = rememberNavController()
                NavGraph(navController, dataStoreManager)
            }
        }
    }
}

@Composable
fun NavGraph(navController: NavHostController, dataStoreManager: DataStoreManager) {
    NavHost(navController = navController, startDestination = "contador") {
        composable("contador") {
            ContadorScreen(navController, dataStoreManager)
        }
        composable("historico") {
            HistoricoScreen(navController, dataStoreManager)
        }
    }

}
