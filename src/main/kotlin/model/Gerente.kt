package model

class Gerente: Funcionario() {

    override fun getSalario(){
        salario = salario + (salario * 0.20)
        println("seu salário de gerente é! $salario")
    }

}
