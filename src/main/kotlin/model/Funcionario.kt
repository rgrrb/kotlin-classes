package model

open class Funcionario () {

    var nome: String = ""
    var salario: Double = 0.0

    open fun getSalario(){
        println("Olá, $nome. Seu salário é $salario!")
    }

}