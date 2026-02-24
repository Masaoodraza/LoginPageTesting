package com.example.calculatorapp
import android.content.Context
import android.widget.Toast
import androidx.activity.compose.BackHandler
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SearchBarDefaults.colors
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LoginPage(modifier: Modifier = Modifier) {
    var userId by remember {
        mutableStateOf("")
    }
    var password by remember {
        mutableStateOf("")
    }
    val context : Context = LocalContext.current


    Scaffold (
        topBar = {
            TopAppBar(
                title = { Text("Login Page") },
                navigationIcon = {
                    Image(
                        painter = painterResource(id = R.drawable.arrow_back),
                        contentDescription = "Logo",
                    )

                },
                colors= TopAppBarDefaults.topAppBarColors(
                    containerColor = Color.Cyan,
                    titleContentColor = Color.Black
                )
                )

        }
    ){ innerPadding->
            Column (
                modifier.padding(innerPadding).fillMaxSize(),
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally
            ){
                Text("Learning State Manegement in Compose",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold
                    )
                Spacer(modifier.size(60.dp))
                Image(
                    painter = painterResource(id = R.drawable.loginapp),
                    contentDescription = "Logo",
                    modifier.size(120.dp)
                )
                Spacer(modifier.size(15.dp))
                Text("Welcome to Login Page",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold
                    )
                Spacer(modifier.size(20.dp))


                OutlinedTextField(
                    value = userId,
                    onValueChange = {
                        userId = it
                    },
                    label = { Text("Enter Username") },
                    leadingIcon = {
                        Image(
                            painter = painterResource(id = R.drawable.userid),
                            contentDescription = "Username"
                        )
                    }
                )
                Spacer(modifier.size(20.dp))

                OutlinedTextField(
                    value = password,
                    onValueChange = {
                        password = it
                    },
                    label = { Text("Enter Password") },
                    leadingIcon ={
                        Image(
                            painter = painterResource(id = R.drawable.userid),
                            contentDescription = "Password"
                        )
                    },


                )
                    Spacer(modifier.size(20.dp))

                Button(
                    onClick = {
                        Toast.makeText(context,"Button Clicked",Toast.LENGTH_SHORT).show()
                        userId=""
                        password=""
                    }

                ) {
                    Text("Click Me !")
                }
                Spacer(modifier.size(20.dp))

                Text(
                    text = "Forgot Password?",
                    color = Color.Black,
                    modifier = Modifier
                        .clickable {
                            Toast.makeText(
                                context,
                                "Forgot Password Clicked",
                                Toast.LENGTH_SHORT
                            ).show()
                        }
                )

                Spacer(modifier.size(20.dp))
                Text("Or sign in with?",
                    modifier= Modifier.clickable{
                        Toast.makeText(
                            context,
                            "Sign Up Clicked",
                            Toast.LENGTH_SHORT
                        ).show()
                    }
                    )
                Spacer(modifier.size(10.dp))


                Row (
                    horizontalArrangement = Arrangement.SpaceEvenly,
                    verticalAlignment = Alignment.CenterVertically
                ){
                    Image(
                        painterResource(R.drawable.facebook),
                        contentDescription ="Facbook Logo",
                        Modifier.size(50.dp).clickable{
                            Toast.makeText(
                                context,
                                "Facebook Clicked",
                                Toast.LENGTH_SHORT
                            ).show()
                        }
                    )
                    Spacer(modifier.width(10.dp))
                    Image(
                        painterResource(R.drawable.google_logo),
                        contentDescription ="Facbook Logo",
                        Modifier.size(33.dp).clickable{
                            Toast.makeText(
                                context,
                                "Google Clicked",
                                Toast.LENGTH_SHORT
                            ).show()
                        }
                    )
                    Spacer(modifier.width(10.dp))

                    Image(
                        painterResource(R.drawable.facebook),
                        contentDescription ="Facbook Logo",
                        Modifier.size(50.dp).clickable{
                            Toast.makeText(
                                context,
                                "Twitter Clicked",
                                Toast.LENGTH_SHORT
                            ).show()
                        }
                    )






                }


            }

    }


}