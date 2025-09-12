fun main(){
    println("Digite um valor: ")
    val valor_1:Double = readLine().toDoubleOrNull() ?: 0

    println("Digite outro valor: ")
    val valor_2:Double = readLine().toDoubleOrNull() ?: 0

    println("A soma entre $valor_1 e $valor_2 é igual a ${valor_1 + valor_2}.")
}