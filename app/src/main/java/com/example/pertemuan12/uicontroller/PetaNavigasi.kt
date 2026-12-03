package com.example.pertemuan12.uicontroller

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import androidx.navigation.NavType
import com.example.pertemuan12.uicontroller.route.DestinasiEntry
import com.example.pertemuan12.uicontroller.route.DestinasiHome
import com.example.pertemuan12.uicontroller.route.DestinasiEdit
import com.example.pertemuan12.uicontroller.route.DestinasiDetail
import com.example.pertemuan12.view.EntrySiswaScreen
import com.example.pertemuan12.view.EditSiswaScreen
import com.example.pertemuan12.view.HomeScreen
import com.example.pertemuan12.view.DetailSiswaScreen

@Composable
fun DataSiswaApp(navController: NavHostController = rememberNavController(), modifier: Modifier = Modifier){
    HostNavigasi(navController = navController, modifier = modifier)
}

@Composable
fun HostNavigasi(
    navController: NavHostController,
    modifier: Modifier = Modifier
){
    NavHost(navController = navController, startDestination = DestinasiHome.route, modifier = modifier ){
        composable(DestinasiHome.route) {
            HomeScreen(
                navigateToItemEntry = { navController.navigate(DestinasiEntry.route) },
                navigateToDetail = { id -> navController.navigate("${DestinasiDetail.route}/$id") },
                navigateToEdit = { id -> navController.navigate("edit_entry/$id") }
            )
        }
        composable(DestinasiEntry.route){
            EntrySiswaScreen(navigateBack = { navController.popBackStack() })
        }
        composable(
            route = DestinasiDetail.routeWithArgs,
            arguments = listOf(navArgument(DestinasiDetail.itemIdArgs) { type = NavType.IntType })
        ) {
            DetailSiswaScreen(
                navigateBack = { navController.popBackStack() },
                navigateToEditItem = { id -> navController.navigate("edit_entry/$id") }
            )
        }
        composable(
            route = DestinasiEdit.route,
            arguments = listOf(navArgument(DestinasiEdit.ARG_ID) { type = NavType.IntType })
        ) { backStackEntry ->
            EditSiswaScreen(
                siswaId = backStackEntry.arguments?.getInt(DestinasiEdit.ARG_ID) ?: 0,
                navigateBack = { navController.popBackStack() }
            )
        }

    }
}