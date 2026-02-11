import model.Produtos

fun main(args: Array<String>) {

    val produtos = arrayOf(
        Produtos("Arroz", 5.90),
        Produtos("Feijão",  12.50),
        Produtos("Macarrão", 6.80),
        Produtos("Açúcar", 4.99),
        Produtos("Café", 18.75)
    )

    var produtoMaior = Produtos()

    for(produto in produtos){
        if(produto.preco > produtoMaior.preco){
            produtoMaior.nome = produto.nome
            produtoMaior.preco = produto.preco
        }

    }
    println("preço: ${produtoMaior.preco}, nome: ${produtoMaior.nome}")

}