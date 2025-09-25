package com.example.practica3

import com.example.practica3.Presenter.cls_RectanguloPresenter
import com.example.practica3.Presenter.cls_TrianguloPresenter
import com.example.practica3.View.cls_RectanguloView
import com.example.practica3.View.cls_TrianguloView

fun main(){
    println("\n=== Menú ===")
    println("1. Calcular Rectángulo")
    println("2. Calcular Triangulo")
    println("3. Salir")
    println("Elige una opcion: ")
    val op=readln().toString()

    when (op) {
        "1" -> calcularRectangulo()
        "2" -> calcularTriangulo()
        "3" ->{
            println("Saliendo...")
        }
        else -> println("Opción no válida")
    }
}

fun calcularTriangulo() {
    println("--- Calculadora Triangulos ---")
    val vista= cls_TrianguloView()
    val presenter= cls_TrianguloPresenter(vista)
    vista.setPresenter(presenter)
    vista.inicio()
}

fun calcularRectangulo() {
    println("--- Calcular Rectangulo--")
    val vista = cls_RectanguloView()
    val presenter = cls_RectanguloPresenter(vista)
    vista.setPresenter(presenter)
    vista.inicio()
}
