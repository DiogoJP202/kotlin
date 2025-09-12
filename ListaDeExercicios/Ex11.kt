fun main(){
    println("Digite a altura da parede: ")
    val alturaMetros:Int = readLine().toIntOrNull() ?: 0

    println("Digite a largura da parede: ")
    val larguraMetros:Int = readLine().toIntOrNull() ?: 0

    val areaParedeMetros:Int = alturaMetros * larguraMetros
    val litrosTintaNecessaria =  areaParedeMetros / 2

    
    println("A área da parede a ser pintada será de ${String.Format("%.0f", areaParedeMetros)} metros e será necessário ${String.Format("%.2f", litrosTintaNecessaria)} Litros de tinta.")
}