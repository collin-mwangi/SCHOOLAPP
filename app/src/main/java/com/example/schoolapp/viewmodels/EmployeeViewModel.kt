package com.example.schoolapp.viewmodels

import android.content.Context
import android.net.Uri
import android.widget.Toast
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.example.schoolapp.models.EmployeeModel
import com.example.schoolapp.navigation.ROUTE_DASHBOARD
import com.example.schoolapp.navigation.ROUTE_VIEWEMPLOYEE
import com.google.firebase.database.FirebaseDatabase
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.tasks.await
import kotlinx.coroutines.withContext
import okhttp3.MediaType.Companion.toMediaTypeOrNull
import okhttp3.MultipartBody
import okhttp3.OkHttpClient
import okhttp3.Request
import okhttp3.RequestBody
import java.io.InputStream

class EmployeeViewModel : ViewModel() {

    val cloudinaryUrl = "https://api.cloudinary.com/v1_1/dj6b3canj/image/upload"
    val upload_preset = "employee_img"
    fun uploadEmployee(
        imageUri: Uri?,
        name: String,
        age: String,
        gender: String,
        nationality: String,
        summary: String,
        salary: String,
        context: Context,
        navController: NavController
    ) {
        viewModelScope.launch(Dispatchers.IO) {
            try {
                val imageUrl = imageUri?.let { uploadToCloudinary(context, it) }
                val ref = FirebaseDatabase.getInstance().getReference("Employees").push()
                val employeeData = mapOf(
                    "id" to ref.key,
                    "name" to name,
                    "age" to age,
                    "nationality" to nationality,
                    "salary" to salary,
                    "gender" to gender,
                    "summary" to summary,
                    "imageUrl" to imageUrl
                )
                ref.setValue(employeeData).await()
                withContext(Dispatchers.Main) {
                    Toast.makeText(context, "Employee saved Successfully", Toast.LENGTH_LONG).show()
                    navController.navigate(ROUTE_VIEWEMPLOYEE)
                }
            } catch (e: Exception) {
                withContext(Dispatchers.Main) {
                    Toast.makeText(context, "Employee not saved", Toast.LENGTH_LONG).show()
                }

            }
        }
    }

    private fun uploadToCloudinary(context: Context, uri: Uri): String {
        val contentResolver = context.contentResolver
        val inputStream: InputStream? = contentResolver.openInputStream(uri)
        val fileBytes = inputStream?.readBytes() ?: throw Exception("image read failed")
        val requestBody = MultipartBody.Builder().setType(MultipartBody.FORM)
            .addFormDataPart("file", "image.jpg")
            .addFormDataPart(name = "upload_preset", upload_preset).build()
        val request = Request.Builder().url(cloudinaryUrl).post(requestBody).build()
        val response = OkHttpClient().newCall(request).execute()
        if (!response.isSuccessful) throw Exception("Upload failed")
        val responseBody = response.body?.string()
        val secureUrl = Regex("\"secure_url\":\"(.*?)\"")
            .find(responseBody ?: "")?.groupValues?.get(1)
        return secureUrl ?: throw Exception("Failed to get image URL")

    }

    private val _employees = mutableStateListOf<EmployeeModel>()
    val employees:List<EmployeeModel> = _employees
    fun fetchEmployees(context: Context) {
        val ref = FirebaseDatabase.getInstance().getReference("Employees")
        ref.get().addOnSuccessListener { snapshot ->
            _employees.clear()
            for (child in snapshot.children){
                val employee = child.getValue(EmployeeModel::class.java)
                employee?.let {
                    it.id = child.key
                    _employees.add(it)
                }
            }

        }.addOnFailureListener {
            Toast.makeText(context, "Failed to load employees", Toast.LENGTH_LONG).show()
        }



    }
    fun deleteEmployee(employeeId: String,context: Context) {
        val ref = FirebaseDatabase.getInstance().getReference("Employees").child(employeeId)
        ref.removeValue().addOnSuccessListener {
            _employees.removeAll{it.id==employeeId}
        }.addOnFailureListener{
            Toast.makeText(context,"Employee not deleted", Toast.LENGTH_LONG).show()

        }

    }
}
