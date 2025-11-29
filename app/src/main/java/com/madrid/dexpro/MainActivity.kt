package com.madrid.dexpro

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.material3.MaterialTheme
import androidx.compose.ui.Modifier
import com.madrid.dexpro.ui.list.PokemonListRoute
import dagger.hilt.android.AndroidEntryPoint
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import androidx.core.view.WindowCompat
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.madrid.dexpro.ui.theme.DexProTheme

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            DexProTheme {
                val navController = rememberNavController()

                NavHost(
                    navController = navController,
                    startDestination = "pokemon_list"
                ) {
                    composable("pokemon_list") {
                        PokemonListRoute(
                            onPokemonClick = { name ->
                                navController.navigate("pokemon_detail/$name")
                            }
                        )
                    }

                    composable(
                        route = "pokemon_detail/{name}",
                        arguments = listOf(navArgument("name") { type = NavType.StringType })
                    ) {
                        val name = it.arguments?.getString("name")!!
                        PokemonDetailScreen(name = name)
                    }
                }
            }
        }


    }
}
