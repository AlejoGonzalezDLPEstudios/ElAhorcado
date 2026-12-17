package com.example.elahorcado.ui.theme

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.blur
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.elahorcado.R

@Composable
fun ahorcado(modifier: Modifier = Modifier) {

    val imagenBG = painterResource(R.drawable.imagenbg)

    var cambiarImagenProceso by remember {mutableStateOf(1)}

    var procesoPerder by remember { mutableStateOf(cambiarImagenProceso) }

    Image(
        modifier = modifier.fillMaxSize().blur(7.dp).background(color = Color.White),
        painter = imagenBG,
        contentDescription = null,
        contentScale = ContentScale.FillHeight,
        alpha = 0.9F

    )




    Column(modifier = modifier.padding(50.dp), verticalArrangement = Arrangement.Top) {

        val ahorcadoResource = when (procesoPerder) {
            1 -> R.drawable.ahorcado_fase_1
            2 -> R.drawable.ahorcado_fase_2
            3 -> R.drawable.ahorcado_fase_3
            4 -> R.drawable.ahorcado_fase_4
            5 -> R.drawable.ahorcado_fase_5
            6 -> R.drawable.ahorcado_fase_6
            7 -> R.drawable.ahorcado_fase_7
            8 -> R.drawable.ahorcado_fase_8
            9 -> R.drawable.ahorcado_fase_9_gameover

            else -> R.drawable.imagennotextura_ahorcado

        }

        val imageModifier = Modifier
            .size(400.dp)
            .padding()

        Image(
            painter = painterResource(ahorcadoResource),
            contentDescription = "Imagenes de la Galeria",
            contentScale = ContentScale.Fit,
            modifier = imageModifier
        )

    }

    Column(modifier = modifier.padding(50.dp), verticalArrangement = Arrangement.Bottom) {

        Row( modifier = modifier) {

            Image(
                painter = painterResource(R.drawable.teclado_q),
                contentDescription = "Letra Q",
                modifier = Modifier.size(40.dp)
            )

            Image(
                painter = painterResource(R.drawable.teclado_w),
                contentDescription = "Letra W",
                modifier = Modifier.size(40.dp)
            )

            Image(
                painter = painterResource(R.drawable.teclado_e),
                contentDescription = "Letra E",
                modifier = Modifier.size(40.dp)
            )

            Image(
                painter = painterResource(R.drawable.teclado_r),
                contentDescription = "Letra R",
                modifier = Modifier.size(40.dp)
            )

            Image(
                painter = painterResource(R.drawable.teclado_t),
                contentDescription = "Letra T",
                modifier = Modifier.size(40.dp)
            )

            Image(
                painter = painterResource(R.drawable.teclado_y),
                contentDescription = "Letra Y",
                modifier = Modifier.size(40.dp)
            )

            Image(
                painter = painterResource(R.drawable.teclado_u),
                contentDescription = "Letra U",
                modifier = Modifier.size(40.dp)
            )

            Image(
                painter = painterResource(R.drawable.teclado_i),
                contentDescription = "Letra I",
                modifier = Modifier.size(40.dp)
            )

            Image(
                painter = painterResource(R.drawable.teclado_o),
                contentDescription = "Letra O",
                modifier = Modifier.size(40.dp)
            )

            Image(
                painter = painterResource(R.drawable.teclado_p),
                contentDescription = "Letra P",
                modifier = Modifier.size(40.dp)
            )
        }
    }

}
//@Composable
//fun Greeting(name: String, modifier: Modifier = Modifier) {
//    Text(
//        text = "Hello $name!",
//        modifier = modifier
//    )
//}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    ElAhorcadoTheme {
        ahorcado(modifier = Modifier)
    }
}