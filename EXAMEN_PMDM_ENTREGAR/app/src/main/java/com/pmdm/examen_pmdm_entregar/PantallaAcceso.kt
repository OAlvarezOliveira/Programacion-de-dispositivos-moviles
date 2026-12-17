package com.pmdm.examen_pmdm_entregar

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.PasswordVisualTransformation

@Composable
fun PantallaAcceso(modifier: Modifier = Modifier,onNavigateTo: (String) -> Unit,onBack: () -> Unit) {
    var usuario by rememberSaveable { mutableStateOf("") }
    var contrasenha by rememberSaveable { mutableStateOf("") }


    Column(modifier = Modifier.background(colorResource(R.color.teal_700)).fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally) {
/*
        Text(stringResource(R.string.login_titulo))
        IconButton(onClick = onBack) {
            Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Volver")
        }
        OutlinedTextField(
            value = usuario,
            onValueChange = {usuario = it},
            label = {Text(stringResource(R.string.login_usuario))}
        )
        OutlinedTextField(
            value = contrasenha,
            onValueChange = {contrasenha = it},
            label = {Text(stringResource(R.string.login_password))},
            visualTransformation = PasswordVisualTransformation()
        )
*/
        Button(onClick = { onNavigateTo(Rutas.PantallaZapatilla.route) }) {  Text(stringResource(R.string.login_entrar))}}
}
