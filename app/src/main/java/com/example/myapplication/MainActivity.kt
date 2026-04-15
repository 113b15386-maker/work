package com.example.myapplication

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.graphics.Color

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            DrinkOrderApp()   // 👈 這行才是關鍵！！
        }
    }
}

@Composable
fun DrinkOrderApp() {

    var selectedDrink by remember { mutableStateOf("珍珠奶茶") }
    var selectedSugar by remember { mutableStateOf("全糖") }
    var selectedIce by remember { mutableStateOf("正常冰") }
    var result by remember { mutableStateOf("") }

    Column(modifier = Modifier.padding(16.dp)) {

        Text(text = "選擇飲料：$selectedDrink", fontSize = 20.sp)

        Spacer(modifier = Modifier.height(16.dp))

        Row {
            listOf("珍珠奶茶", "紅茶", "綠茶").forEach { drink ->
                Button(
                    onClick = { selectedDrink = drink },
                    modifier = Modifier.padding(4.dp),
                    colors = ButtonDefaults.buttonColors(
                        if (selectedDrink == drink) Color.Gray else Color.LightGray
                    )
                ) {
                    Text(drink)
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        Text("甜度選擇：")
        Row {
            listOf("全糖", "半糖", "無糖").forEach { sugar ->
                Button(
                    onClick = { selectedSugar = sugar },
                    modifier = Modifier.padding(4.dp),
                    colors = ButtonDefaults.buttonColors(
                        if (selectedSugar == sugar) Color.Gray else Color.LightGray
                    )
                ) {
                    Text(sugar)
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        Text("冰塊選擇：")
        Row {
            listOf("正常冰", "少冰", "去冰").forEach { ice ->
                Button(
                    onClick = { selectedIce = ice },
                    modifier = Modifier.padding(4.dp),
                    colors = ButtonDefaults.buttonColors(
                        if (selectedIce == ice) Color.Gray else Color.LightGray
                    )
                ) {
                    Text(ice)
                }
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        Button(onClick = {
            result = "你點的是：$selectedDrink + $selectedSugar + $selectedIce"
        }) {
            Text("確認訂單")
        }

        Spacer(modifier = Modifier.height(16.dp))

        Text(text = result, fontSize = 18.sp)
    }
}