fun main(){
    println("Digite o valor de A: ")
    val A:Double = readLine().toDoubleOrNull() ?: 0.0

    println("Digite o valor de B: ")
    val B:Double = readLine().toDoubleOrNull() ?: 0.0

    println("Digite o valor de C: ")
    val C:Double = readLine().toDoubleOrNull() ?: 0.0

    val Delta:Double = B**2-4*A*C

    println("Valor de Delta é de ${String.Format("%.2f", Delta)}")
}