fun main(){
    println("Digite a distância em KM percorrida: ")
    val distancia = readLine().toIntOrNull() ?: 0
    println("Digite a quantidade de dias que ele foi alugado: ")
    val dias = readLine().toIntOrNull() ?: 0

    val valorFinal:Double = (dias * 90) + (distancia * 0.20)
    print("O valor final a ser pago será R\$${String.Format("%.2f", valorFinal)}")
}