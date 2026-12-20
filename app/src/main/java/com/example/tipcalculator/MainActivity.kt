package com.example.tipcalculator

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.tipcalculator.ui.theme.TipCalculatorTheme
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderDefaults
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.material3.RadioButton
import androidx.compose.material3.RadioButtonDefaults

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            TipCalculatorTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Greeting(
                        name = "Android",
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    var orderSum by remember { mutableStateOf("") } //Сумма заказа
    var dishCount by remember { mutableStateOf("") } //Кол-во заказанных блюд
    var tips by remember { mutableFloatStateOf(0f) } //Процент чаевых
    val discount = when (dishCount.toIntOrNull() ?: 0) { //Скидка
        in 1..2 -> 3
        in 3..5 -> 5
        in 6..10 -> 7
        in 11..Int.MAX_VALUE -> 10
        else -> 0
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(Color(0xFFF7F5FA))
            .padding(16.dp),
        verticalArrangement = Arrangement.Top
    ) {

        Row(
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "Сумма заказа:",
                fontSize = 12.sp,
                color = Color.Black
            )
            Spacer(modifier = Modifier.width(8.dp))
            BasicTextField(
                value = orderSum,
                onValueChange = { orderSum = it },
                modifier = Modifier
                    .width(120.dp)
                    .background(Color(0xFFFFB3D1))
                    .padding(4.dp),
                textStyle = TextStyle(
                    fontSize = 12.sp,
                    color = Color.Black
                ),
                singleLine = true, //экранная клавиатура
                keyboardOptions = KeyboardOptions(
                    keyboardType = KeyboardType.Decimal
                )
            )
           }

        Spacer(modifier = Modifier.height(16.dp))
        Row(
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "Количество блюд:",
                fontSize = 12.sp,
                color = Color.Black
            )
            Spacer(modifier = Modifier.width(8.dp))
            BasicTextField(
                value = dishCount, //переменная кол-во блюд
                onValueChange = { dishCount = it },
                modifier = Modifier
                    .width(45.dp)
                    .background(Color(0xFFFFB3D1))
                    .padding(4.dp),
                textStyle = TextStyle(
                    fontSize = 12.sp,
                    color = Color.Black
                ),
                singleLine = true,
                keyboardOptions = KeyboardOptions(
                    keyboardType = KeyboardType.Number
                )
            )
            }

        Spacer(modifier = Modifier.height(32.dp))
        Text(
            text = "Чаевые:",
            fontSize = 12.sp,
            color = Color.Black
        )
        Slider(
            value = tips, //Текущее положение ползунка
            onValueChange = { tips = it }, //когда передвигаем ползунок
            valueRange = 0f..25f, //диапазон допустимые значения
            modifier = Modifier.fillMaxWidth(),
            colors = SliderDefaults.colors(
                thumbColor = Color(0xFF5265A4),
                activeTrackColor = Color(0xFF5265A4),
                inactiveTrackColor = Color(0xFFDFDDF1)
            )
        )

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween //первый слева, второй справа
        ) {
            Text(
                text = "0",
                fontSize = 18.sp,
                color = Color.Black
            )
            Text(
                text = "25",
                fontSize = 18.sp,
                color = Color.Black
            )
        }

        Spacer(modifier = Modifier.height(16.dp))
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.Top
        ) {
            Text(
                text = "Скидка:",
                fontSize = 18.sp,
                color = Color.Black,
                modifier = Modifier.padding(top = 12.dp)
            )
            Row(
                modifier = Modifier.weight(1f),
                horizontalArrangement = Arrangement.SpaceEvenly //равномерно
            ) {
                for (percent in listOf(3, 5, 7, 10)) { //список, перебираем с хэлп цикла
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        RadioButton(
                            selected = discount == percent,
                            onClick = null,
                            modifier = Modifier.size(40.dp),
                            colors = RadioButtonDefaults.colors(
                                selectedColor = Color(0xFF6750A4),
                                unselectedColor = Color.Gray
                            )
                        )
                        Text(
                            text = "$percent%",
                            fontSize = 18.sp,
                            color = Color.Black
                        )
                    }
                }
            }
        }

        }
    }


@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    TipCalculatorTheme {
        Greeting("Android")
    }
}