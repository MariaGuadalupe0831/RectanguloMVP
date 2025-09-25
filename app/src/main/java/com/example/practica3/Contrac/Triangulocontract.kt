package com.example.practica3.Contrac

interface Triangulocontract {
    interface TrianguloModel{
        fun CalcularArea(lado1: Float, lado2:Float,lado3: Float): Float
        fun CalcualrPerimetro(lado1: Float,lado2: Float,lado3: Float): Float
        fun VerificarTriangulo(lado1: Float,lado2: Float,lado3: Float): Boolean
        fun CalcularTipoTriangulo(lado1: Float, lado2: Float,lado3: Float): String
    }
    interface TrianguloPresenter{
        fun CalculaArea(lado1: Float,lado2: Float,lado3: Float)
        fun CalculaPerimetro(lado1: Float, lado2: Float,lado3: Float)
        fun CalcularTipoTriangulo(lado1: Float,lado2: Float,lado3: Float)
    }
    interface TrianguloVista{
        //fun ShowMenu()
        fun ShowArea(Area: Float)
        fun ShowPerimetro(Perimetro: Float)
        fun ShowTipo(Tipo: String)
        fun ShowError()
    }
    interface RectanguloModel {
        fun CalcularArea(largo: Float, ancho: Float): Float
        fun CalcularPerimetro(largo: Float, ancho: Float): Float
        fun esRectangulo(largo: Float, ancho: Float): Boolean
    }

    interface RectanguloPresenter {
        fun calcularArea(largo: Float, ancho: Float)
        fun calcularPerimetro(largo: Float, ancho: Float)
    }

    interface RectanguloView {
        fun ShowArea(Area: Float)
        fun ShowPerimetro(Perimetro: Float)
        fun ShowError(mensaje: String)
    }
}