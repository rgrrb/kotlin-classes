package model

class ContaBancaria(var nomeTitular: String) {

    private var saldo: Double = 1000.0

    fun consultar(){
        println("Saldo na conta $saldo")
    }

    fun sacar(saque: Double){
        saldo -= saque
        println("saque realizado com sucesso! total restante $saldo")
    }
    fun depositar(deposito: Double){
        saldo += deposito
        println("Novo saldo! $saldo ")
    }

}