package com.animalcards.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.animalcards.app.ui.AnimalCardsScreen
import com.animalcards.app.ui.theme.AnimalCardsTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            AnimalCardsTheme {
                AnimalCardsScreen()
            }
        }
    }
}
