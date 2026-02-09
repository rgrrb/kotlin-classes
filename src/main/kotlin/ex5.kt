fun main(args: Array<String>) {

    val numero = readln()!!.toInt()
    var numeroFatorial = numero - 1

    var resultadoFatorial = numero
    while(numeroFatorial > 0){
        resultadoFatorial = (resultadoFatorial * numeroFatorial)
        numeroFatorial--

    }
    println(resultadoFatorial)
}