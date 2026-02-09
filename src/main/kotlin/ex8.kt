import model.ContaBancaria


fun main() {

    var contaBancaria = ContaBancaria("Rogerio")

    var sacar = 1
    var deposito =  2
    var saldo = 3

    var escolha = readln()!!.toInt()

    if(escolha == 1){
        var valor = readln()!!.toDouble()
        contaBancaria.sacar(valor)
    }
    if(escolha == 2){
        var valor = readln()!!.toDouble()
        contaBancaria.depositar(valor)
    }
    if(escolha == 3){
        contaBancaria.consultar()
    }

}