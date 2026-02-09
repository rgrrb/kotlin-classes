fun main(args: Array<String>) {

    val listaDeCompra = mutableListOf(86,74,68,17,2,86,72,61,3,71)

    val soma = listaDeCompra.reduce { total, element ->
       total + element
    }

    println(soma)

}