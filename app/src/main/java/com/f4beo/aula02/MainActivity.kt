package com.f4beo.aula02

import android.os.Bundle
import android.widget.TextView
import androidx.activity.ComponentActivity

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        //Exercício 1 e 3 (variáveis e interpolação)
        var nome = "Fábio Leonardo"
        var idade = 19
        var altura = 1.80

        val mainText: TextView = findViewById(R.id.mainText)
        fun mostrar(texto: String) {
            mainText.text = texto
        }
        var frase = "Meu nome é ${nome}, tenho $idade e meço $altura"

        mostrar(frase)

        //Exercício 2
        var escala: String? = "Grande"
        println(escala)
        escala = null
        val tam = escala?.length
        println(tam)

        //Exercicio 4
        fun calculadoraDesconto(valor: Double, desconto: Double): Double{ //entra valor e desconto, sai valor descontado
            return valor * (desconto/100)
        }

        println("200 reais com 10% de desconto fica: ${calculadoraDesconto(200.0, 10.0)}")

        //Exercício 5
        val temperatura = 18
        val calor = when (temperatura){
            in -20..0 -> "Muito Frio"
            in 1..10 -> "Frio"
            in 11..24 -> "OK"
            in 25..33 -> "Quente"
            in 34..49 -> "Muito Quente"
            else -> "Você está morto"
        }

        println(calor)

        //Exercício 6
        class Aluno(val nome: String, val matricula: Int, val faculdade: String){

            fun apresentar(){
                println("Meu nome é ${this.nome}, estudo na instituição ${this.faculdade}")
            }

            fun dizerMatricula(){
                println("Minha Matricula é ${this.matricula}")
            }

        }

        val aluno1 = Aluno("Fabio", 1241308788, "Unit")
        aluno1.apresentar()
        aluno1.dizerMatricula()
    }
}