fun main(args: Array<String>) {

    val listaDeNumeros = mutableListOf(86,74,68,17,2,86,72,61,3,71)
    println("$listaDeNumeros esses são os números presentes na lista")
    val result = listaDeNumeros.filter { it % 2 != 0}
    println(result)
}