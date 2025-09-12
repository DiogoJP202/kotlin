fun main(){
    println("Digite um número: ")
    val numero = readLine().toDoubleOrNull() ?: 0.0
    
    println("O antecessor de $numero é ${numero -1}\nO sucessorde $numero é ${numero +1}")
}