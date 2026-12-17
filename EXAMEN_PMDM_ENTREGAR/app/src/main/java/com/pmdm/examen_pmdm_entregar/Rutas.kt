package com.pmdm.examen_pmdm_entregar

sealed class Rutas(val route: String) {
    object PantallaAcceso : Rutas(route = "PantallaAcceso")
    object PantallaPrincipal : Rutas("PantallaPrincipal")
    object PantallaReserva : Rutas("PantallaReserva")
    object PantallaPonentes : Rutas("PantallaPonentes")

}