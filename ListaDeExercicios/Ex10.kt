fun main(){
    println("Quanto você tem de dinheiro na carteira em reais: ")
    val dinheiroEmCarteira:Double = readLine().toDoubleOrNull() ?: 0.0
    val quantidadeConvertidaEmDolares:Double = dinheiroEmCarteira * 5.35

    println("Com o valor R\$${String.Format("%.2f", dinheiroEmCarteira)} reais de sua carteira, é possível comprar até \$${"%.2f", quantidadeConvertidaEmDolares} doláres.")
}