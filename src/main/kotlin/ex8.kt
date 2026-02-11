import model.ContaBancaria


fun main() {

    var contaBancaria = ContaBancaria("Rogerio")

    print("Digite 1 para sacar, 2 para realizar um deposito ou 3 para ver o saldo: ")

    val sacar = 1
    val deposito =  2
    val saldo = 3

    val escolha = readln()!!.toInt()

    if(escolha == 1){
        print("digite o valor do seu saque:")
        val valor = readln()!!.toDouble()
        contaBancaria.sacar(valor)
    }
    if(escolha == 2){
        print("digite o valor do seu depósito:")
        val valor = readln()!!.toDouble()
        contaBancaria.depositar(valor)
    }
    if(escolha == 3){
        contaBancaria.consultar()
    }

}