fun main(){
    println("Digite uma distância em metros: ")
    val distancia:Int = readLine().toIntOrNull() ?: 0

    println("Distância de ${distancia * 100} Cm")
    println("Distância de $distancia M")
    println("Distância de ${distancia * 39.3701} Cm")
}