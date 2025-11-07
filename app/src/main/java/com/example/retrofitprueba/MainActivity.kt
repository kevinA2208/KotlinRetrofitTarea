package com.example.retrofitprueba

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.example.retrofitprueba.ui.screens.CatScreen
import com.example.retrofitprueba.ui.theme.RetrofitPruebaTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            RetrofitPruebaTheme {
                CatScreen()
            }
        }
    }
}