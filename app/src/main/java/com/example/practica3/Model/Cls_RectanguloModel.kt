package com.example.practica3.Model

import com.example.practica3.Contrac.Triangulocontract
class Cls_RectanguloModel: Triangulocontract.RectanguloModel {
    override fun CalcularArea(largo: Float, ancho: Float): Float {
        return largo * ancho;
    }

    override fun CalcularPerimetro(largo: Float, ancho: Float): Float {
        return 2*(largo+ancho);
    }

    override fun esRectangulo(largo: Float, ancho: Float): Boolean {
        return largo != ancho
    }
}