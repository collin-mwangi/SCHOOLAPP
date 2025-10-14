package com.example.schoolapp.ui.theme.screens.employee
import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.ActivityResultLauncher
import androidx.activity.result.contract.ActivityResultContract
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.animation.AnimatedContent
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Divider
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.modifier.modifierLocalOf
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.LineHeightStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.app.GrammaticalInflectionManagerCompat
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navOptions
import coil.compose.AsyncImage
import com.example.schoolapp.R
import com.example.schoolapp.viewmodels.EmployeeViewModel
import kotlinx.coroutines.sync.Mutex


@OptIn(ExperimentalMaterial3Api::class)
@Composable
 fun addEmployeeScreen(navController: NavController) {
    var name by remember { mutableStateOf("") }
    var age by remember { mutableStateOf("") }
    var gender by remember { mutableStateOf("choose") }
    var nationality by remember { mutableStateOf("") }
    var salary by remember { mutableStateOf("") }
    var summary by remember { mutableStateOf("") }
    val imageUri = rememberSaveable { mutableStateOf<Uri?>(value = null) }
    val launcher = rememberLauncherForActivityResult(ActivityResultContracts.GetContent())
    { uri: Uri? ->
        uri.let {
            imageUri.value = it
        }

    }
    val context = LocalContext.current
    val employeeViewModel: EmployeeViewModel = viewModel()
    Card(
        modifier = Modifier.padding(24.dp),
        elevation = CardDefaults.cardElevation(6.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            horizontalAlignment = Alignment.CenterHorizontally

        ) {

            Text(
                "Add New Employee",
                fontSize = 24.sp,
                color = Color(color = 0xFF004D40)

            )
            Spacer(modifier = Modifier.height(12.dp))
            Card(
                shape = CircleShape,
                elevation = CardDefaults.cardElevation(6.dp),
                modifier = Modifier.size(140.dp)
                    .clickable { launcher.launch("image/*") }
            ) {
                AnimatedContent(targetState = imageUri.value, label = "") { targetUri ->
                    AsyncImage(
                        model = targetUri ?: R.drawable.ic_person,
                        contentDescription = "Employee Image",
                        contentScale = ContentScale.Crop,
                        modifier = Modifier.fillMaxSize()
                    )
                }

            }
            Spacer(modifier = Modifier.height(8.dp))
            Text("Tap to upload picture", color = Color.Black)
            Divider(
                modifier = Modifier.padding(vertical = 20.dp),
                color = Color.Black,
                thickness = 1.dp
            )
            OutlinedTextField(
                value = name,
                onValueChange = { name = it },
                label = { Text("Enter your name") },
                placeholder = { Text("Please enter your name") },
                leadingIcon = { Icon(Icons.Default.Person, contentDescription = null) })
            Spacer(modifier = Modifier.height(12.dp))


            OutlinedTextField(
                value = age,
                onValueChange = { age = it },
                label = { Text("Enter your age") },
                placeholder = { Text("Please enter your age") },
                keyboardOptions = KeyboardOptions.Default.copy(keyboardType = KeyboardType.Number),
                leadingIcon = { Icon(Icons.Default.Person, contentDescription = null) })
            Spacer(modifier = Modifier.height(12.dp))

            OutlinedTextField(
                value = nationality,
                onValueChange = { nationality = it },
                label = { Text("Enter your nationality") },
                placeholder = { Text("Please enter your nationality") },
                leadingIcon = { Icon(Icons.Default.Person, contentDescription = null) })
            Spacer(modifier = Modifier.height(12.dp))

            OutlinedTextField(
                value = salary,
                onValueChange = { salary = it },
                label = { Text("Enter  salary") },
                placeholder = { Text("Please enter salary") },
                leadingIcon = { Icon(Icons.Default.Person, contentDescription = null) })
            Spacer(modifier = Modifier.height(12.dp))

            var expanded by remember { mutableStateOf(false) }
            var genderOptions = listOf("Male", "Female", "Others")

            ExposedDropdownMenuBox(
                expanded = expanded,
                onExpandedChange = { expanded = !expanded },
                modifier = Modifier.fillMaxWidth().padding(vertical = 6.dp)

            ) {
                OutlinedTextField(
                    value = gender,
                    onValueChange = {},
                    readOnly = true,
                    label = { Text("Select Gender") },
                    trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded) },
                    modifier = Modifier.menuAnchor().fillMaxWidth()

                )
                ExposedDropdownMenu(
                    expanded = expanded,
                    onDismissRequest = { expanded = false }
                ) {
                    genderOptions.forEach { option ->
                        DropdownMenuItem(
                            text = { Text(option) },
                            onClick = {
                                gender = option
                                expanded = false
                            }
                        )
                    }
                }

            }

            OutlinedTextField(
                value = summary,
                onValueChange = { summary = it },
                label = { Text("Enter Summary") },
                modifier = Modifier.fillMaxWidth().padding(vertical = 6.dp).height(120.dp),
                placeholder = { Text("Please enter summary") },
                maxLines = 5,
                leadingIcon = { Icon(Icons.Default.Person, contentDescription = null) })

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                Button(
                    onClick = {},
                    modifier = Modifier.width(140.dp),
                    shape = RoundedCornerShape(12.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = Color.Red)
                ) { Text("CANCEL", modifier = Modifier, color = Color.Black) }
                Button(
                    onClick = {
                        employeeViewModel.uploadEmployee(
                            imageUri.value,
                            name,
                            age,
                            gender,
                            nationality,
                            summary,
                            salary,
                            context,
                            navController
                        )
                    },
                    modifier = Modifier.width(140.dp),
                    shape = RoundedCornerShape(12.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = Color.Green)
                ) { Text("Save", modifier = Modifier, color = Color.Black) }
            }
        }
    }
}




    @Preview(showBackground = true, showSystemUi = true)
    @Composable
    fun addEmployeeScreenPreview() {
        addEmployeeScreen(navController = rememberNavController())
    }
