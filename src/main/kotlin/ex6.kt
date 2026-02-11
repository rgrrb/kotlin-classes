import model.Pessoa

fun main(args: Array<String>) {

    val pessoa = Pessoa()

    pessoa.nome = "Mário"
    pessoa.idade = 16
    pessoa.cidade = "São José dos Campos"

    pessoa.imprimirPessoa()
}