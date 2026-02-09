package model

open class Pessoa(var idade: Int = 0,var cidade: String = "") {

    open fun imprimirPessoa () {
        println("A pessoa tem $idade anos e mora em $cidade")
    }
}