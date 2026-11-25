package com.example.writeworld

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.example.writeworld.navigation.WriteWorldScreen
import com.example.writeworld.ui.theme.WriteWorldTheme

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            WriteWorldTheme {
                WriteWorldScreen()
            }
        }
    }
}
