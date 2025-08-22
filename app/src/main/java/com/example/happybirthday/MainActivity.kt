package com.example.happybirthday

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.happybirthday.ui.theme.HappyBirthdayTheme


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            HappyBirthdayTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background){
                    GreetingImage(message = stringResource(R.string.HappyBirthdayTag), from = stringResource(R.string.From))
                }
            }
        }
    }
}

@Composable
fun GreetingText(message: String, from: String,modifier: Modifier = Modifier){

    Column(

        verticalArrangement = Arrangement.Center,
        modifier = modifier
            .fillMaxSize()
            .padding(8.dp)
    ) {
        Text(
            text = message,
            fontSize = 100.sp,
            lineHeight = 116.sp,
            modifier = modifier,
            textAlign = TextAlign.Center,


            )
        Text(
            text = from,
            fontSize = 36.sp,
            modifier = modifier
                .padding(20.dp)
                .align(alignment = Alignment.CenterHorizontally),


            )
    }

}

@Composable
fun GreetingImage(message: String, from: String, modifier: Modifier = Modifier) {
    val image = painterResource(R.drawable.androidparty)
    Box {
        Image(
            painter = image,
            contentDescription = null,
            //met du texte qui va permerttre de mettre l'app talback qui va faire parler l'app (on doit télécharger)
            contentScale = ContentScale.Crop,
            //permet de forcer l'image sur tout l'étendu de l'écran
            alpha = 0.6F
            //opacité
        )
        GreetingText(
            message = message,
            from = from,
            modifier = Modifier
                //.fillMaxSize()
                .padding(8.dp)
        )
    }

}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    HappyBirthdayTheme {
        GreetingImage(stringResource(R.string.HappBirthdayText),
            stringResource(R.string.Destinataire)
        )
    }
}

/*@Preview(showBackground = true)
@Composable
fun HappyBirthdayPreview() {
    HappyBirthdayTheme {
        GreetingImage("Happy Birthday Sam","From Emma")
    }
}*/