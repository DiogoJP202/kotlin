fun main(){
    println("Digite quantidade de dias trabalhados: ")
    val diasTrabalhados:Int = readLine().toIntOrNull() ?: 0
    val salarioRecebido = (8 * 25) * diasTrabalhados

    println("Valor recebido de salário é de R\$${"%.2f", salarioRecebido}")
}