package com.example.schoolapp.ui.theme.screens.dashboard

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountBox
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.ExitToApp
import androidx.compose.material.icons.filled.MailOutline
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material.icons.filled.Share
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Color.Companion.Gray
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.example.schoolapp.navigation.ROUTE_ADDEMPLOYEE
import com.example.schoolapp.navigation.ROUTE_DASHBOARD
import com.example.schoolapp.ui.theme.screens.employee.addEmployeeScreen

class dashboard {
}
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun dashboardScreen(navController: NavController){
    var selectedItem = remember { mutableStateOf(0) }
    Scaffold (
        topBar = {
            TopAppBar(title = { Text("Nairobi County", fontSize = 24.sp) },
                actions = {
                    Icon(Icons.Default.ExitToApp, contentDescription = "Log Out",
                        tint = Color.White)
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = Color(0xFF004048), titleContentColor = Color.White))

        },
        bottomBar = {
            NavigationBar (containerColor = Color(0xFF004040)){
                NavigationBarItem(
                    selected = selectedItem.value ==0,
                    onClick = {selectedItem.value =0},
                    icon = { Icon(Icons.Filled.Phone, contentDescription = "Call") },
                    label = {Text("Call")}
                )
            NavigationBarItem(
                selected = selectedItem.value ==1,
                onClick = {selectedItem.value = 1},
                icon = {Icon(Icons.Filled.Email, contentDescription = "Email")},
                label = {Text("Email")}
            )
            NavigationBarItem(
                selected = selectedItem.value == 2,
                onClick = {selectedItem.value = 2},
                icon = {Icon(Icons.Filled.Share, contentDescription = "Share")},
                label = {Text("Share")}
            )
            }
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier.fillMaxSize().padding(innerPadding)

        ) {
            Text("Welcome to Nairobi County App", fontSize = 24.sp, color = Color(0xFF004040))
            Row(
                modifier = Modifier.fillMaxWidth().padding(bottom = 16.dp, top = 10.dp),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                Card(
                    modifier = Modifier.size(100.dp),
                    colors = CardDefaults.cardColors(containerColor = Color(0xFFE0F021)),
                    elevation = CardDefaults.cardElevation(4.dp),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Column(
                        modifier = Modifier.fillMaxSize(),
                        verticalArrangement = Arrangement.Center,
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text("200", fontSize = 20.sp, color = Color(0xFF004040))
                        Text("Employee", fontSize = 14.sp, color = Gray)

                    }

                }
                Card(
                    modifier = Modifier.size(100.dp),
                    colors = CardDefaults.cardColors(containerColor = Color(0xFFE0F2F1)),
                    elevation = CardDefaults.cardElevation(4.dp),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Column(
                        modifier = Modifier.fillMaxSize(),
                        verticalArrangement = Arrangement.Center,
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text("85", fontSize = 20.sp, color = Color(0xFFE0F2F1))
                        Text("Subcounties", fontSize = 14.sp, color = Gray)
                    }
                }
                Card(
                    modifier = Modifier.size(100.dp),
                    colors = CardDefaults.cardColors(containerColor = Color(0xFFE0F2F1)),
                    elevation = CardDefaults.cardElevation(4.dp),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Column(
                        modifier = Modifier.fillMaxSize(),
                        verticalArrangement = Arrangement.Center,
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text("400", fontSize = 20.sp, color = Gray)
                        Text("Wards", fontSize = 14.sp, color = Gray)

                    }
                }
            }
            Card (
                modifier = Modifier.fillMaxWidth().padding(8.dp).clickable(onClick = {navController.navigate(
                    ROUTE_ADDEMPLOYEE
                )}),
                elevation = CardDefaults.cardElevation(6.dp),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = Color(0xFFE0F2F1))
            ){
                Row (modifier = Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically ){

                    Icon(Icons.Filled.Person,
                        contentDescription = "Add Employee",
                        modifier = Modifier.size(40.dp),
                        tint = Color(0XFF004D40))
                    Spacer(modifier = Modifier.width(20.dp))
                    Column {
                        Text("Add Employee",
                            fontSize = 18.sp,
                            color = Color.Black)
                        Text("Register New Employee",
                            fontSize = 14.sp,
                            color = Gray
                        )
                    }
                }
            }

            Card (
                modifier = Modifier.fillMaxWidth().padding(8.dp),
                elevation = CardDefaults.cardElevation(6.dp),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = Color(0xFFE0F2F1))
            ){
                Row (modifier = Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically ){

                    Icon(Icons.Filled.Add,
                        contentDescription = "Add Employee",
                        modifier = Modifier.size(40.dp),
                        tint = Color(0XFF004D40))
                    Spacer(modifier = Modifier.width(20.dp))
                    Column {
                        Text("Add Employee",
                            fontSize = 18.sp,
                            color = Color.Black)
                        Text("Register New Employee",
                            fontSize = 14.sp,
                            color = Gray
                        )
                    }
                }
            }

            Card (
                modifier = Modifier.fillMaxWidth().padding(8.dp),
                elevation = CardDefaults.cardElevation(6.dp),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = Color(0xFFE0F2F1))
            ){
                Row (modifier = Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically ){

                    Icon(Icons.Filled.MailOutline,
                        contentDescription = "Add Employee",
                        modifier = Modifier.size(40.dp),
                        tint = Color(0XFF004D40))
                    Spacer(modifier = Modifier.width(20.dp))
                    Column {
                        Text("Add Bursary",
                            fontSize = 18.sp,
                            color = Color.Black)
                        Text("Register New Bursary",
                            fontSize = 14.sp,
                            color = Gray
                        )
                    }
                }
            }

            Card (
                modifier = Modifier.fillMaxWidth().padding(8.dp),
                elevation = CardDefaults.cardElevation(6.dp),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = Color(0xFFE0F2F1))
            ){
                Row (modifier = Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically ){

                    Icon(Icons.Filled.ShoppingCart,
                        contentDescription = "Add Employee",
                        modifier = Modifier.size(40.dp),
                        tint = Color(0XFF004D40))
                    Spacer(modifier = Modifier.width(20.dp))
                    Column {
                        Text("Add Shop Services",
                            fontSize = 18.sp,
                            color = Color.Black)
                        Text("Register Shop Services",
                            fontSize = 14.sp,
                            color = Gray
                        )
                    }
                }
            }

            Card (
                modifier = Modifier.fillMaxWidth().padding(8.dp),
                elevation = CardDefaults.cardElevation(6.dp),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = Color(0xFFE0F2F1))
            ){
                Row (modifier = Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically ){

                    Icon(Icons.Filled.AccountBox,
                        contentDescription = "Add Employee",
                        modifier = Modifier.size(40.dp),
                        tint = Color(0XFF004D40))
                    Spacer(modifier = Modifier.width(20.dp))
                    Column {
                        Text("Add Other Services",
                            fontSize = 18.sp,
                            color = Color.Black)
                        Text("Register Other Services", modifier = Modifier.clickable{(ROUTE_DASHBOARD)},
                            fontSize = 14.sp,
                            color = Gray
                        )
                    }
                }
            }








        }
    }
}

@Preview(showSystemUi = true, showBackground = true)
@Composable
fun dashboardScreenPreview(){
    dashboardScreen(rememberNavController())
}


