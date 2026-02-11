package model

class Gerente: Funcionario() {

    override fun getSalario(){
        salario = salario + (salario * 0.20)
        println("Olá, $nome. Seu salário de gerente é! $salario")
    }

}
