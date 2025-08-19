fun main() {
    val massa = 10.0
    val aceleracao = 2.0

    val forca = calcularForca(massa, aceleracao)
    println("A força é: $forca N")
}

fun calcularForca(massa: Double, aceleracao: Double): Double {
    return massa * aceleracao
}