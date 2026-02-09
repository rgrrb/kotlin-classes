package model

open class Funcionario (var nome: String, var salario: Double) {

    open fun getSalario(){
        println("seu salário é $salario!")
    }

}