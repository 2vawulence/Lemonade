package com.example.lemonade

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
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
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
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
                    topBar = { BarreSuperieureLemonade() }
                ) { padding ->
                    ApplicationLemonade(modifier = Modifier.padding(padding))
                }
            }
        }
    }
}

// la barre du haut en jaune, jsp si c'est la bonne façon de faire mais ca marche
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BarreSuperieureLemonade(modifier: Modifier = Modifier){
    CenterAlignedTopAppBar(
        title = {
            Text(text = stringResource(id = R.string.app_name), fontSize = 24.sp, color = Color.Black)
        },
        colors = TopAppBarDefaults.centerAlignedTopAppBarColors(
            containerColor = Color(0xFFFFD54F) //jaune
        ),
        modifier = modifier
    )
}

@Composable
fun ApplicationLemonade(modifier: Modifier = Modifier) {

    //etape 1 = arbre, 2 = citron, 3 = citronade, 4 = verre vide
    var etape by rememberSaveable { mutableIntStateOf(1) }
    var clic by rememberSaveable{mutableIntStateOf(0)}   // nombre de clic quil reste a faire

    var img = R.drawable.lemon_tree
    var desc = R.string.lemon_tree_content_description
    var txt = R.string.selecting

    if(etape==1){
        img = R.drawable.lemon_tree
        desc = R.string.lemon_tree_content_description
        txt = R.string.selecting
    }else if(etape == 2){
        img=R.drawable.lemon_squeeze
        desc=R.string.lemon_content_description
        txt = R.string.tapping
    }
    else if (etape==3) {
        img = R.drawable.lemon_drink
        desc = R.string.lemonade_content_description
        txt=R.string.drinking
    } else {
        img=R.drawable.lemon_restart
        desc=R.string.empty_glass_content_description
        txt = R.string.restart
    }

    // pour afficher le nb de clic en plus si on est a l'étape 2
    var txt2 = stringResource(id=txt)
    if(etape==2){
        txt2 = stringResource(id=txt) + " (" + clic + " fois restantes)"
    }

    Column(horizontalAlignment = Alignment.CenterHorizontally,
        modifier = modifier
            .fillMaxSize()
            .background(Color.White)
            .wrapContentSize(Alignment.Center)) {

        Button(onClick = {
            // ici on gere le clic sur le bouton selon l'etape ou on est
            if (etape == 1) {
                etape = 2
                clic = Random.nextInt(2,5) // entre 2 et 4
            } else if (etape == 2) {
                clic = clic - 1
                if (clic <= 0) {
                    etape = 3
                }
            } else if(etape==3){
                etape=4
            } else if (etape == 4) {
                etape = 1
            }
        },
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFA5D6A7)), //vert clair
            shape = MaterialTheme.shapes.medium) {
            Image(painter = painterResource(id = img),
                contentDescription = stringResource(id=desc),
                modifier = Modifier.padding(8.dp))
        }

        Spacer(modifier = Modifier.height(16.dp))

        Text(text = txt2, fontSize = 18.sp, color= Color.Black)
    }
}

@Preview(showBackground = true)
@Composable
fun ApercuLemonade() {
    LemonadeTheme {
        ApplicationLemonade()
    }
}
