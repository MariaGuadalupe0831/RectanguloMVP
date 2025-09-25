package com.example.practica3.Presenter

import com.example.practica3.Contrac.Triangulocontract
import com.example.practica3.Model.Cls_TrianguloModel

class cls_TrianguloPresenter(private  val vista: Triangulocontract.TrianguloVista): Triangulocontract.TrianguloPresenter {
    private val modelo: Triangulocontract.TrianguloModel= Cls_TrianguloModel()

    override fun CalculaArea(lado1: Float, lado2: Float, lado3: Float) {
        if(modelo.VerificarTriangulo(lado1,lado2,lado3)){
            val a=modelo.CalcularArea(lado1,lado2,lado3)
            vista.ShowArea(a)
        }else{
            vista.ShowError()
        }
    }

    override fun CalculaPerimetro(lado1: Float, lado2: Float, lado3: Float) {
        if(modelo.VerificarTriangulo(lado1,lado2,lado3)){
            val p=modelo.CalcualrPerimetro(lado1,lado2,lado3)
            vista.ShowPerimetro(p)
        }else{
            vista.ShowError()
        }
    }

    override fun CalcularTipoTriangulo(
        lado1: Float,
        lado2: Float,
        lado3: Float
    ) {
        if(modelo.VerificarTriangulo(lado1,lado2,lado3)){
            val t=modelo.CalcularTipoTriangulo(lado1,lado2,lado3)
            vista.ShowTipo(t)
        }else{
            vista.ShowError()
        }
    }

}