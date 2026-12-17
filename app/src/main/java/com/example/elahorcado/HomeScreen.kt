package com.example.elahorcado

import android.R.attr.singleLine
import android.service.autofill.OnClickAction
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.Label
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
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
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.SemanticsActions.OnClick
import androidx.compose.ui.text.Placeholder
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.elahorcado.ui.theme.ElAhorcadoTheme

@Composable
fun HomeScreen(
//    quantityOptions: List<Pair<Int, Int>>,
//    onNextButtonClicked: (Int) -> Unit,
    modifier: Modifier = Modifier,
    onClick: () -> Unit
) {


    val imagenBG = painterResource(R.drawable.imagenbg)

    val imagenTitulo = painterResource(R.drawable.logo_titulo_juego_ahorcado_kotlin)
    
    var nombreDelJugador by remember { mutableStateOf("") }




    Image(
        modifier = modifier.fillMaxSize().blur(20.dp).background(color = Color.Black),
        painter = imagenBG,
        contentDescription = null,
        contentScale = ContentScale.FillHeight,
        alpha = 0.9F

    )

    Image(
        modifier = modifier.padding(bottom = 500.dp).padding(horizontal = 5.dp).padding(5.dp).size(450.dp),
        painter = imagenTitulo,
        contentDescription = "Titulo: EL AHORCADO"
    )

    Column(modifier.padding(horizontal = 50.dp).padding(top = 300.dp)) {

        OutlinedTextField(
            value = nombreDelJugador,
            onValueChange = { nombreDelJugador = it},
            label = {Text("NombrePlayer")},
            placeholder = {Text("Escriba su nombre aquí")},
            singleLine = true,
            isError = nombreDelJugador.isBlank(),
            modifier = Modifier.size(width = 300.dp, height = 70.dp).padding(horizontal = 24.dp),
        )
        
        val botonEmpezar : String = "EMPEZAR JUEGO";

        if (!nombreDelJugador.isBlank()) {

            Button(
                onClick = onClick,
                modifier = Modifier.padding(top = 50.dp).padding(horizontal = 67.dp)
            ) { 
                Text(botonEmpezar)
            }
        } else {
            Button(
                onClick = onClick,
                modifier = Modifier.padding(top = 20.dp).padding(horizontal = 67.dp)
            ) {
                Text(botonEmpezar)
            }
        }

    }



}





@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    ElAhorcadoTheme {
        HomeScreen(
            onClick = {},
            modifier = Modifier,
        )
    }
}
