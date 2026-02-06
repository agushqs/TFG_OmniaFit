package com.example.tfg_omniafit.navigation

sealed class Destinos (val ruta: String){
    object Inicio : Destinos("inicio")

    object Nutricion : Destinos("nutricion")

    object Perfil : Destinos("perfil")

    object Rutinas : Destinos("rutinas")

    object Sueno : Destinos("sueno")
}