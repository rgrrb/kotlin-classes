package model

open class Pessoa(var idade: Int = 0,var nome: String = "", var cidade: String = "") {

    open fun imprimirPessoa () {
        println("$nome tem $idade anos e mora em $cidade")
    }
}