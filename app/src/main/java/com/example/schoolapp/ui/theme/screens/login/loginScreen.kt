import android.R
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.example.schoolapp.navigation.ROUTE_LOGIN
import com.example.schoolapp.navigation.ROUTE_REGISTER
import com.example.schoolapp.ui.theme.screens.register.registerScreen
import com.example.schoolapp.viewmodels.AuthViewModel


@Composable
fun loginScreen(navController: NavController) {

        var email by remember { mutableStateOf("") }
        var password by remember { mutableStateOf("") }
        var authViewModel: AuthViewModel = viewModel()
        var context= LocalContext.current
        var fullname by remember { mutableStateOf("") }



        Column(modifier = Modifier.fillMaxSize().padding(horizontal = 30.dp, vertical = 24.dp),
            horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.Center) {
            Text("Login Here",
                fontSize = 36.sp ,
                fontWeight = FontWeight.Bold,
                color = Color.Blue,
                textAlign = TextAlign.Center,
                modifier = Modifier.fillMaxWidth())
            Image(painter = painterResource(id = com.example.schoolapp.R.drawable.logo),
                contentDescription = "App login",
                modifier = Modifier.size(140.dp))

            OutlinedTextField(value = email,
                onValueChange = {email=it},
                label = {Text("Enter Email") },
                placeholder = {Text("Please enter email") },
                leadingIcon = {Icon(Icons.Default.Email,contentDescription = null) })

            Spacer(modifier = Modifier.height(12.dp))
            OutlinedTextField(value = password,
                onValueChange = {password=it},
                label = {Text("Enter Password") },
                placeholder = {Text("Please enter password") },
                leadingIcon = {Icon(Icons.Default.Lock,contentDescription = null)},
                visualTransformation = PasswordVisualTransformation())
            Spacer(modifier = Modifier.height(12.dp))

            Button(onClick = {authViewModel.login(email=email,password=password,navController=navController,context = context)
            }, modifier = Modifier.fillMaxWidth().height(50.dp), colors = ButtonDefaults.buttonColors(containerColor = Color.Black)) { Text("Login", color = Color.White, fontSize = 20.sp)}

            Text("Not registered")
            Text("Register here", modifier = Modifier.clickable{ navController.navigate(ROUTE_LOGIN
            ) }, color = Color.Blue, fontWeight = FontWeight.Bold)
        }
}
@Preview(showBackground = true, showSystemUi = true)
@Composable
fun loginScreenPreview(){
    loginScreen(rememberNavController())
}



