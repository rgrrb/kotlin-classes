fun main(args: Array<String>) {

    val people = mutableListOf(10, 22, 24)

    val nonMinors = people.filter { it > 18 }

    val nonMinorsMedia = nonMinors.reduce{total, pessoas -> total + pessoas}

    val nonMinorsQuantity = nonMinors.size

    println(nonMinorsMedia / nonMinorsQuantity)

}