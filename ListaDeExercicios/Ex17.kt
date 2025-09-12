fun main() {
    println("Digite a quantidade de cigarros fumados por dia: ")
    val qtdCigarros = readLine()?.toIntOrNull() ?: 0

    println("Digite há quantos anos fuma: ")
    val anosFumando = readLine()?.toIntOrNull() ?: 0

    val totalDias = anosFumando * 365
    val totalCigarros = qtdCigarros * totalDias
    val minutosPerdidos = totalCigarros * 10
    val diasPerdidos = minutosPerdidos / 1440  

    println("Você perderá aproximadamente $diasPerdidos dias de vida.")
}