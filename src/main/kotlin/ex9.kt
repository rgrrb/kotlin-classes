import model.ContaBancaria
import model.Funcionario
import model.Gerente


fun main() {

    var funcionario = Funcionario()
    funcionario.nome = "Rogerio"
    funcionario.salario = 1500.0

    println("${funcionario.nome}, ${funcionario.salario}")


    var gerente = Gerente()

    gerente.nome = "rogerio gerente"
    gerente.salario = 1500.0

    gerente.getSalario()

}