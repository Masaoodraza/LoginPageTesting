package com.example.calculatorapp
import android.content.Context
import android.widget.Toast
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun Calculator(modifier: Modifier = Modifier) {
    val context: Context = LocalContext.current

    var num1 by rememberSaveable {
        mutableStateOf("")
    }
    var num2 by rememberSaveable {
        mutableStateOf("")
    }
    Column (
        modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ){
        Text("Digital Calculator",
            fontSize = 22.sp,
            fontStyle = FontStyle.Normal,
            color = Color.Blue
            )
        Spacer(modifier.size(15.dp))
        TextField(
            value = num1,
            onValueChange = {
                num1 = it
            },
            label = { Text("Enter First number") }
        )
        Spacer(modifier.size(15.dp))
        TextField(
            value = num2,
            onValueChange = {
                num2=it
            },
            label = { Text("Enter Second number") }
        )
        Spacer(modifier.size(15.dp))
        Row(
            horizontalArrangement = Arrangement.SpaceEvenly,
            verticalAlignment = Alignment.CenterVertically,

        ){
            Button(
                onClick = {
                    var result= num1.toInt() + num2.toInt()
                    Toast.makeText(context,"Result is $result",Toast.LENGTH_SHORT).show()
                }

            ) {
                Text("Add")
            }
            Spacer(modifier.size(5.dp))
            Button(
                onClick = {
                    var result= num1.toInt() - num2.toInt()
                    Toast.makeText(context,"Result is $result",Toast.LENGTH_SHORT).show()
                }

            ) {
                Text("Sub")
            }
            Spacer(modifier.size(5.dp))

            Button(
                onClick = {
                    var result= num1.toInt() * num2.toInt()
                    Toast.makeText(context,"Result is $result",Toast.LENGTH_SHORT).show()
                }

            ) {
                Text("Mul")
            }
            Spacer(modifier.size(5.dp))
            Button(
                onClick = {
                    var result= num1.toInt() / num2.toInt()
                    Toast.makeText(context,"Result is $result",Toast.LENGTH_SHORT).show()
                }

            ) {
                Text("Div")
            }

        }
    }
    
}