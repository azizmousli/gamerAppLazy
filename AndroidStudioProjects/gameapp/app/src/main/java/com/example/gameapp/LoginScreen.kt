package com.example.gameapp

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import kotlinx.coroutines.launch

@Composable
fun LoginScreen(navController: NavController) {
    val scope = rememberCoroutineScope()
    val snackbarHostState = remember { SnackbarHostState() }

    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var emailError by remember { mutableStateOf(false) }
    var passwordError by remember { mutableStateOf(false) }

    // Validation temps réel
    LaunchedEffect(email) { emailError = !isValidEmail(email) }
    LaunchedEffect(password) { passwordError = password.length < 6 }

    Scaffold(
        snackbarHost = { SnackbarHost(snackbarHostState) },
        modifier = Modifier.fillMaxSize()
    ) { padding ->
        Box(modifier = Modifier.fillMaxSize()) {
            Image(
                painter = painterResource(id = R.drawable.logo_gamer),  // Bg login (adapte à tes images)
                contentDescription = null,
                modifier = Modifier.fillMaxSize()
            )
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding)
                    .padding(16.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                Image(painterResource(R.drawable.logo_gamer), contentDescription = null)  // Logo

                Spacer(modifier = Modifier.height(50.dp))

                OutlinedTextField(
                    value = email,
                    onValueChange = { email = it },
                    label = { Text("Email") },
                    isError = emailError,
                    modifier = Modifier.fillMaxWidth()
                )
                if (emailError) Text("Email invalide", color = MaterialTheme.colorScheme.error)

                Spacer(modifier = Modifier.height(16.dp))

                OutlinedTextField(
                    value = password,
                    onValueChange = { password = it },
                    label = { Text("Mot de passe") },
                    visualTransformation = PasswordVisualTransformation(),
                    isError = passwordError,
                    modifier = Modifier.fillMaxWidth()
                )
                if (passwordError) Text("Min 6 caractères", color = MaterialTheme.colorScheme.error)

                Spacer(modifier = Modifier.height(20.dp))

                Button(
                    onClick = {
                        if (!emailError && !passwordError && email.isNotEmpty() && password.isNotEmpty()) {
                            navController.navigate("home")
                        } else {
                            scope.launch { snackbarHostState.showSnackbar("Vérifiez vos données") }
                        }
                    },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("Login")
                }

                Spacer(modifier = Modifier.height(16.dp))

                // Autres boutons
                TextButton(onClick = { navController.navigate("forgot") }) {
                    Text("Forgot Password?")
                }
                Button(onClick = { scope.launch { snackbarHostState.showSnackbar("Coming soon") } }) {
                    Text("Facebook")
                }
                Button(onClick = { scope.launch { snackbarHostState.showSnackbar("Coming soon") } }) {
                    Text("Google")
                }
                TextButton(onClick = { navController.navigate("signup") }) {
                    Text("Register Now")
                }
            }
        }
    }
}

fun isValidEmail(email: String): Boolean {
    return android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches()
}