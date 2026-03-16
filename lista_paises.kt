fun main(){
    val paisesCapitales = mapOf(
        "Argentina" to "Buenos Aires",
        "Colombia" to "Bogotá",
        "Brasil" to "Brasilia",
        "Venezuela" to "Caracas",
        "España" to "Madrid"
    )
    for((pais, capital) in paisesCapitales){
        println("$pais,$capital")
    }

}
