package com.rohit.composeassessment

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.rohit.composeassessment.ui.components.ErrorOverlay
import com.rohit.composeassessment.ui.screens.ProductDetailScreen
import com.rohit.composeassessment.ui.screens.ProductListScreen
import com.rohit.composeassessment.ui.screens.ProfileScreen
import com.rohit.composeassessment.ui.theme.ComposeAssessmentTheme
import com.rohit.composeassessment.viewmodel.ProductViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ComposeAssessmentTheme {
                MainApp()
            }
        }
    }
}

@Composable
fun MainApp() {
    val navController = rememberNavController()
    val viewModel: ProductViewModel = viewModel()

    NavHost(navController = navController, startDestination = "list") {
        composable("list") {
            ProductListScreen(navController, viewModel)
        }
        composable(
            route = "details/{productId}",
            arguments = listOf(navArgument("productId") { type = NavType.IntType })
        ) { backStackEntry ->
            val productId = backStackEntry.arguments?.getInt("productId")
            val product = viewModel.products.find { it.id == productId }
            if (product != null) {
                ProductDetailScreen(product, navController, viewModel)
            }
        }
        composable("profile") {
            ProfileScreen(navController)
        }
    }

    if (viewModel.showErrorPage) {
        ErrorOverlay(onClose = { viewModel.showErrorPage = false })
    }
}
