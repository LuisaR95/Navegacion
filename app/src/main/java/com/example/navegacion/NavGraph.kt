package com.example.navegacion

import android.health.connect.datatypes.ExerciseRoute
import androidx.compose.runtime.Composable
import androidx.navigation.*
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController



sealed class Screen(val route: String){

    object Lista : Screen("pantallla")


    object Detalle: Screen("detalle/{productoId}"){
        fun crearRuta(id: Int)= "detalle/$id"
    }
}

@Composable
fun NavGraph(){

    val navController = rememberNavController()

    /* Acceso a las diferentes pantallas*/
    NavHost(navController, startDestination = Screen.Lista.route){
        composable(Screen.Lista.route){

                ListaProductoScreen(
                    onProductoClick={ id ->
                        navController.navigate(Screen.Detalle.crearRuta(id))
                    }
                )
        }

        composable(Screen.Detalle.route, arguments = listOf(navArgument("productoId")  {type=
            NavType.IntType})){ backStackEntry ->
            val productoId = backStackEntry.arguments?.getInt("productoId")?: return@composable

                DetalleProductosScreen(
                    productoId = productoId,
                    onBack = { navController.popBackStack()}
                )
        }

    }
}