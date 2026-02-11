fun main(args: Array<String>) {

    var numero = mutableListOf(5,2,3)
5

    fun calculoFatorial(numero: Int){
        var numero = numero
        var numeroFatorial = numero - 1

        while(numeroFatorial > 0){
            numero = (numero * numeroFatorial)
            numeroFatorial--

        }
        println(numero)
    }

    numero.forEach { numerofatorial ->
        calculoFatorial(numerofatorial)
    }



}