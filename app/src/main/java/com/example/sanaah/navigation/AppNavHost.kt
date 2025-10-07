package com.example.sanaah.navigation

import LoginScreen
import android.annotation.SuppressLint
import android.app.Application
import android.os.Build
import android.widget.Toast
import androidx.annotation.RequiresApi
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.sanaah.R
import com.example.sanaah.ui.screens.auth.RegisterScreen
import com.example.sanaah.ui.screens.dashboards.FarmerDashboardScreen
import com.example.sanaah.ui.screens.home.HomeScreen
import com.example.sanaah.ui.screens.intent.IntentScreen
import com.example.sanaah.ui.screens.products.AddProductScreen
import com.example.sanaah.ui.screens.products.ProductsScreen
import com.example.sanaah.ui.screens.products.UpdateProductScreen
import com.example.sanaah.ui.screens.products.UserScreen
import com.example.sanaah.ui.screens.splash.SplashScreen


@Composable
fun AppNavHost(
    modifier: Modifier = Modifier,
    navController: NavHostController = rememberNavController(),
    startDestination: String = ROUT_SPLASH,
) {
    val context = LocalContext.current
    val application = context.applicationContext as Application


    NavHost(
        navController = navController,
        startDestination = startDestination,
        modifier = modifier
    ) {

        composable(ROUT_HOME) {
            HomeScreen(
                navController = navController,
            )
        }
        composable(ROUT_SPLASH) {
            SplashScreen(
                navController)
        }
        composable(ROUT_INTENT) {
            IntentScreen(navController)
        }

        // AUTHENTICATION
        composable(ROUT_REGISTER) {
            RegisterScreen(navController)

        }

        composable(ROUT_LOGIN) {
            LoginScreen(navController)

        }


        composable(ROUT_FARMERDASHBOARD) {
            FarmerDashboardScreen(navController)

        }


        //Product
        composable(ROUT_ADD_PRODUCT) {
            AddProductScreen(navController)
        }
        composable(ROUT_VIEW_PRODUCTS) {
            ProductsScreen(navController)
        }

        composable(ROUT_USER_PRODUCTS) {
            UserScreen(navController)
        }
        composable(ROUT_UPDATE_PRODUCT,
            arguments = listOf(navArgument("productId")
            {type = NavType.StringType})) {
                backStackEntry ->
            val productId = backStackEntry.arguments?.getString("productId")!!
            UpdateProductScreen(navController,productId)
        }

        //End







    }}
