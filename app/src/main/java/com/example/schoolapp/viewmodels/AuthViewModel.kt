package com.example.schoolapp.viewmodels

import android.annotation.SuppressLint
import android.widget.Toast
import androidx.compose.material3.TopAppBarState
import androidx.lifecycle.ViewModel
import androidx.navigation.NavController
import com.example.schoolapp.models.UserModel
import com.example.schoolapp.navigation.ROUTE_DASHBOARD
import com.example.schoolapp.navigation.ROUTE_LOGIN
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.database.FirebaseDatabase
import com.google.firebase.database.core.Context

class AuthViewModel: ViewModel() {
    private val auth: FirebaseAuth= FirebaseAuth.getInstance()
    fun signup(fullname:String, username: String,email: String,password: String,confirmPassword: String,navController: NavController,context: android.content.Context) {
        if (fullname.isBlank()|| username.isBlank() || email.isBlank() || password.isBlank() || confirmPassword.isBlank()) {
            Toast.makeText(context, "Please fill all the fields", Toast.LENGTH_LONG).show()
            return
        }
        if (password != confirmPassword) {
            Toast.makeText(context, "Passwords do not match", Toast.LENGTH_LONG).show()
        }
        auth.createUserWithEmailAndPassword(email, password).addOnCompleteListener {
            task ->
            if (task.isSuccessful) {
                val userId = auth.currentUser?.uid ?: ""
                val user = UserModel( fullname=fullname,username = username, email = email, userId = userId)
                saveUserToDatabase(user, navController, context)
            } else {
                Toast.makeText(context, "Registration failed", Toast.LENGTH_LONG).show()
            }
        }

        }
    private fun saveUserToDatabase(user: UserModel,navController: NavController,context: android.content.Context){
        val ddRef = FirebaseDatabase.getInstance().getReference("User/${user.userId}")
        ddRef.setValue(user).addOnCompleteListener {
            task ->
            if (task.isSuccessful){
                Toast.makeText(context,"user Registered successfully",Toast.LENGTH_LONG).show()
                navController.navigate(ROUTE_LOGIN){
                    popUpTo(id = 0)
                }
            }else{
                Toast.makeText(context,"Failed to save User",Toast.LENGTH_LONG).show()
            }
        }
    }
        fun login(email: String,password: String,navController: NavController,context: android.content.Context) {
            if (email.isBlank() || password.isBlank()) {
                Toast.makeText(context, "Email password required", Toast.LENGTH_LONG).show()
            }
                auth.signInWithEmailAndPassword(email, password).addOnCompleteListener { task ->
                    if (task.isSuccessful) {
                        Toast.makeText(context, "Login Successful", Toast.LENGTH_LONG).show()
                        navController.navigate(ROUTE_DASHBOARD) {
                            popUpTo(id = 0)
                        }
                    } else {
                        Toast.makeText(context, "Login Failed", Toast.LENGTH_LONG).show()
                    }
                }
            }

}



