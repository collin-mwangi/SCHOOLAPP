package com.example.schoolapp.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.schoolapp.models.EmployeeListScreen
import com.example.schoolapp.ui.theme.screens.dashboard.dashboardScreen
import com.example.schoolapp.ui.theme.screens.employee.addEmployeeScreen
//import com.example.schoolapp.ui.theme.screens.login.loginScreen
import com.example.schoolapp.ui.theme.screens.register.registerScreen
import loginScreen

@Composable
fun AppNavHost(navController: NavHostController= rememberNavController(),startDestination: String=ROUTE_REGISTER) {
    NavHost(navController = navController, startDestination = startDestination) {
        composable(ROUTE_REGISTER) { registerScreen(navController) }
        composable(ROUTE_LOGIN) { loginScreen(navController) }
        composable(ROUTE_DASHBOARD) { dashboardScreen(navController) }
        composable(ROUTE_ADDEMPLOYEE) { addEmployeeScreen(navController) }
        composable(ROUTE_VIEWEMPLOYEE) { EmployeeListScreen(navController) }
    }
}