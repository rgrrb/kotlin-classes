package model

open class Carro{

    private var kilometragem: Double = 0.0

    fun rodar(km: Double){
        this.kilometragem = km
    }
    fun verificarKm (): Double {
        return kilometragem
    }

    var modelo: String = ""
        get(){
            return field.uppercase()
        }
    var ano: Int = -1
        set(value) {
            field = if (value > 0) value else 0
        }

    open fun acelerar () {
        println("vrum vrum vrum vrum vrum vrum")
    }
}