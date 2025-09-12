fun main(){
    println("Digite um número:")
    val numero:Double = readLine().toDoubleOrNull() ?: 0.0

    println("O dobro de $numero é ${numero*2}")
    println("A terça parte de $numero é ${String.Format("%.2f", (numero/3))}")
}