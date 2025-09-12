fun main(){
    println("Nota 1: ")
    val nota1:Double = readLine().toDoubleOrNull() ?: 0.0

    println("Nota 2: ")
    val nota2:Double = readLine().toDoubleOrNull() ?: 0.0

    println("A média entre $nota1 e $nota2 é igual a ${(nota1 + nota2) / 2})
}