package com.example.lemonade

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.ui.graphics.Color
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.lemonade.ui.theme.LemonadeTheme
import kotlin.random.Random

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            LemonadeTheme {
                Scaffold(
                    modifier = Modifier.fillMaxSize(),
                    topBar = { LemonadeTopBar() }
                ) { innerPadding ->
                    LemonadeApp(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}

/**
 * Bande jaune en haut de l'écran avec le titre "Lemonade" centré.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LemonadeTopBar(modifier: Modifier = Modifier) {
    CenterAlignedTopAppBar(
        title = {
            Text(
                text = stringResource(id = R.string.app_name),
                fontSize = 24.sp
            )
        },
        colors = TopAppBarDefaults.centerAlignedTopAppBarColors(
            containerColor = Color(0xFFFFD54F) // bande jaune
        ),
        modifier = modifier
    )
}

/**
 * Composable principal : gère l'état (étape actuelle + nombre de pressions
 * restantes) et affiche l'écran correspondant.
 */
@Composable
fun LemonadeApp(modifier: Modifier = Modifier) {

    // 1 = citronnier, 2 = citron à presser, 3 = citronnade, 4 = verre vide
    var currentStep by rememberSaveable { mutableIntStateOf(1) }

    // Nombre de pressions encore nécessaires pour presser le citron
    var squeezeCount by rememberSaveable { mutableIntStateOf(0) }

    val (imageResourceId, contentDescriptionId, textResourceId) = when (currentStep) {
        1 -> Triple(R.drawable.lemon_tree, R.string.lemon_tree_content_description, R.string.selecting)
        2 -> Triple(R.drawable.lemon_squeeze, R.string.lemon_content_description, R.string.tapping)
        3 -> Triple(R.drawable.lemon_drink, R.string.lemonade_content_description, R.string.drinking)
        else -> Triple(R.drawable.lemon_restart, R.string.empty_glass_content_description, R.string.restart)
    }

    // Texte affiché : on ajoute le nombre de pressions restantes pendant l'étape 2
    val displayText = if (currentStep == 2) {
        "${stringResource(id = textResourceId)} ($squeezeCount fois restantes)"
    } else {
        stringResource(id = textResourceId)
    }

    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = modifier
            .fillMaxSize()
            .background(Color.White)
            .wrapContentSize(Alignment.Center)
    ) {
        Button(
            onClick = {
                when (currentStep) {
                    1 -> {
                        // Étape 1 -> 2 : on choisit un nombre aléatoire de pressions (2 à 4 inclus)
                        currentStep = 2
                        squeezeCount = Random.nextInt(2, 5) // borne haute exclusive -> 2,3,4
                    }
                    2 -> {
                        // Il faut presser plusieurs fois avant de passer à l'étape 3
                        squeezeCount--
                        if (squeezeCount <= 0) {
                            currentStep = 3
                        }
                    }
                    3 -> currentStep = 4
                    4 -> currentStep = 1
                }
            },
            colors = ButtonDefaults.buttonColors(
                containerColor = Color(0xFFA5D6A7) // vert clair
            ),
            shape = MaterialTheme.shapes.medium
        ) {
            Image(
                painter = painterResource(id = imageResourceId),
                contentDescription = stringResource(id = contentDescriptionId),
                modifier = Modifier.padding(8.dp)
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = displayText,
            fontSize = 18.sp
        )
    }
}

@Preview(showBackground = true)
@Composable
fun LemonadePreview() {
    LemonadeTheme {
        LemonadeApp()
    }
}