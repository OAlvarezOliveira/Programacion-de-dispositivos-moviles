package com.pmdm.calculadorahipoteca

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.pmdm.calculadorahipoteca.ui.theme.CalculadoraHipotecaTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            CalculadoraHipotecaTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    interes(
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun interes(modifier: Modifier = Modifier) {
    var capitalInicial by remember { mutableStateOf("") }
    var aportacionAnual by remember { mutableStateOf("") }
    var interesAnual by remember { mutableStateOf("") }

    var mensajeResultado by remember { mutableStateOf("") }


    var listaValores by remember { mutableStateOf(listOf("")) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(25.dp),
        verticalArrangement = Arrangement.Top,
        horizontalAlignment = Alignment.CenterHorizontally,

        ) {
        OutlinedTextField(
            modifier = Modifier.fillMaxWidth(),
            value = capitalInicial,
            onValueChange = { capitalInicial = it },
            label = { Text("Capital inicial:") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            singleLine = true
        )

        OutlinedTextField(
            modifier = Modifier.fillMaxWidth(),
            value = aportacionAnual,
            onValueChange = { aportacionAnual = it },
            label = { Text("Aportación anual:") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            singleLine = true
        )
        OutlinedTextField(
            modifier = Modifier.fillMaxWidth(),
            value = interesAnual,
            onValueChange = { interesAnual = it },
            label = { Text("Interés anual: ") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            singleLine = true
        )

        Button(
            modifier = Modifier.fillMaxWidth(),
            onClick = {
                mensajeResultado = valorarInteres(interesAnual.toInt())
                listaValores = mostrarEvolucion(
                    interesAnual.toDouble(),
                    capitalInicial.toDouble(),
                    aportacionAnual.toDouble()
                )
            }

        ) { Text("Valorar el tipo de interés") }


        Text(mensajeResultado)

        for (i in listaValores) {
            Text(i)
        }
    }

}

fun valorarInteres(interesAnual: Int): String {

    var mensaje = when {
        interesAnual >= 8 -> "estimación optimista"
        interesAnual in 1..3 -> "estimación conservadora"
        interesAnual in 4..7 -> "estimación moderada"
        else -> "el valor no es válido "
    }
    return mensaje
}

fun mostrarEvolucion(
    interesAnual: Double,
    capitalInicial: Double,
    aportacionAnual: Double,
    tiempo: Int = 3
): List<String> {


    val listaValores = mutableListOf("")
    var capAcumulado = 0.0
    var capInicial = 0.0;
    for (i in 1..tiempo) {

        var capAportado = (capitalInicial + capInicial + aportacionAnual)

        capInicial = aportacionAnual * i;
        var interesGanado = capAportado * (interesAnual / 100)
        var capTotal = capAportado + capAcumulado + interesGanado
        capAcumulado += interesGanado
        var interesAcumulado = capTotal * (interesAnual / 100)
//
//        if (i == 1){
//            listaValores.add(String.format("Año ${i}: Capital aportado: %.2f € | Interés ganado: %.2f €  | Capital total: %.2f € \n", capAportado,interesGanado,capTotal))
//        }
//        else{
//            listaValores.add(String.format("Año ${i}: Capital aportado: %.2f € | Interés ganado: %.2f €  | Capital total: %.2f € \n", capAportado,interesAcumulado,capTotal))
//            }
        listaValores.add("--------------- ${i} --------------")
        listaValores.add(capAportado.toString())
        listaValores.add(capInicial.toString())
        listaValores.add(interesGanado.toString())
        listaValores.add(capTotal.toString())
        listaValores.add(capAcumulado.toString())
        listaValores.add(interesAcumulado.toString())
    }


    return listaValores
}


@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    CalculadoraHipotecaTheme {
        interes()
    }
}