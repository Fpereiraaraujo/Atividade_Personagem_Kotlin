package com.example.app.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.app.model.personagensExemplo
import com.example.app.ui.DetalhePersonagemScreen
import com.example.app.ui.ListaPersonagensScreen

@Composable
fun AppNavHost() {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = "lista") {
        composable("lista") {
            ListaPersonagensScreen(
                personagens = personagensExemplo,
                onPersonagemClick = { index ->
                    navController.navigate("detalhe/$index")
                }
            )
        }

        composable(
            route = "detalhe/{index}",
            arguments = listOf(navArgument("index") { type = NavType.IntType })
        ) { backStackEntry ->
            val index = backStackEntry.arguments?.getInt("index") ?: 0
            val personagem = personagensExemplo.getOrNull(index)
            if (personagem != null) {
                DetalhePersonagemScreen(
                    personagem = personagem,
                    onBack = { navController.popBackStack() }
                )
            }
        }
    }
}
