import model.Carro
import model.CarroTunado

fun main(args: Array<String>) {

    var i = 0
    while(i < 100){
        i++
        if(i % 5 == 0 && i % 3 == 0){
            println("$i + BatataQuente")
        }else if(i % 5 == 0){
            println("$i + Quente")
        }else if(i % 3 == 0){
            println("$i + Batata")
        }

    }


}