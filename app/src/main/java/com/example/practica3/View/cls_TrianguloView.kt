package com.example.practica3.View

import com.example.practica3.Contrac.Triangulocontract

class cls_TrianguloView: Triangulocontract.TrianguloVista {
    private lateinit var presenter : Triangulocontract.TrianguloPresenter

    fun setPresenter(presentador: Triangulocontract.TrianguloPresenter){
        presenter=presentador
    }

    fun inicio(){
        println("--- Calculadora de Triangulos ---")
        println("Captura el lado 1 del triangulo")
        val l1 =readln().toFloat()
        println("Captura el lado 2 del triangulo")
        val l2 =readln().toFloat()
        println("Captura el lado 3 del triangulo")
        val l3 =readln().toFloat()

        println("--- Menu de opciones...")
        println("[1]    Calcular el Area...")
        println("[2]    Calcular el Perimetro...")
        println("[3]    Calcular el Tipo...")
        println("Elije una opcion...")
        val op=readln().toString()

        when(op){
            "1"->presenter.CalculaArea(l1,l2,l3)
            "2"->presenter.CalculaPerimetro(l1,l2,l3)
            "3"->presenter.CalcularTipoTriangulo(l1,l2,l3)
        }
    }

    override fun ShowArea(Area: Float) {
        println("El area del triangulo es : ${Area} m2")
    }

    override fun ShowPerimetro(Perimetro: Float) {
        println("El perimetro del Triangulo es : ${Perimetro}")
    }

    override fun ShowTipo(Tipo: String) {
        println("El Triangulo Capturado es : ${Tipo}")
    }

    override fun ShowError() {
        println("El triangulo Capturado no es posible segunsus lados")
    }

}