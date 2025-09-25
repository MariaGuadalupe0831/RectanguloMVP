package com.example.practica3.Presenter

import com.example.practica3.Contrac.Triangulocontract
import com.example.practica3.Model.Cls_RectanguloModel

class cls_RectanguloPresenter(private  val vista: Triangulocontract.RectanguloView): Triangulocontract.RectanguloPresenter {
    private val modelo: Triangulocontract.RectanguloModel= Cls_RectanguloModel()

    override fun calcularArea(largo: Float, ancho: Float) {
        if (largo<=0 || ancho<=0){
            vista.ShowError("Las medidas deben ser mayores a 0")
        }else{
            val a=modelo.CalcularArea(largo,ancho)
            vista.ShowArea(a)
        }
    }

    override fun calcularPerimetro(largo: Float, ancho: Float) {
        if (largo<=0 || ancho<=0){
            vista.ShowError("Las medidas deben ser mayores a 0")
            return
        }else if(largo==ancho){
            vista.ShowError("Las medidas corresponden a un cuadrado")
            return
        }else{
            val p=modelo.CalcularPerimetro(largo,ancho)
            vista.ShowPerimetro(p)
        }
    }
}