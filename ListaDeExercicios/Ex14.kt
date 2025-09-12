fun main(){
    println("Digite o salário do funcionário: ")
    var salario:Double = readLine().toDoubleOrNull() ?: 0.0
    salario += salario * 0.05

    println("O novo salário é de R\$${String.Format("%.2f", salario)}")
}