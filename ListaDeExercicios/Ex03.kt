fun main(){
    print("Nome do Funcionário: ")
    val nomeFuncionario = readLine()
    print("Salário: ")
    val salarioFuncionario = readLine()?.toDoubleOrNull() ?: 0.0
    print("O funcionário $nomeFuncionario tem um salário de R\$${String.Format("%.2f", salarioFuncionario)} em julho.")
}