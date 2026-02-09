
fun main(args: Array<String>) {

    val produtos = mapOf(
        "Arroz" to 25.90,
        "Feijão" to 12.50,
        "Macarrão" to 6.80,
        "Açúcar" to 4.99,
        "Café" to 18.75
    )

    var maiorPreço: Double = 0.0
    var nomeProduto = ""
    for(produto in produtos){
        if(produto.value > maiorPreço){
            maiorPreço = produto.value
            nomeProduto = produto.key
        }

    }
    println("preço: $maiorPreço, nome: $nomeProduto")

}