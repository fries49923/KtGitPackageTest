package com.example.ktgitpackagetest

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.ktgitpackagetest.ui.theme.KtGitPackageTestTheme
import com.example.mathmodule.MathHelper

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            KtGitPackageTestTheme {
                MainPage()
            }
        }
    }
}

@Composable
fun MainPage() {

    var dispAddFunText by remember { mutableStateOf("按下按鈕產生數字") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(
                horizontal = 20.dp,
                vertical = 50.dp
            )
    ) {
        Text(text = dispAddFunText)

        Button(onClick = {
            val num1 = (1..99).random()
            val num2 = (1..99).random()
            val helper = MathHelper()
            val result = helper.add(num1, num2)
            dispAddFunText = "隨機數字: $num1 + $num2 = $result"
        }) {
            Text("產生並相加")
        }
    }
}

@Preview(showBackground = true)
@Composable
fun MainPagePreview() {
    KtGitPackageTestTheme {
        MainPage()
    }
}