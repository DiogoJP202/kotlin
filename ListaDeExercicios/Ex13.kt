fun main(){
    println("Digite o preço do produto: ")
    val preco:Double = readLine().toDoubleOrNull ?: 0.0
    
    println("Preço do produto com desconto de 5% é de ${String.Format("%.2f", (preco + (preco * 0.05)))}")
}