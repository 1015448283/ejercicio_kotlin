fun main(){

    val numeros = listOf(1,2,3,4,5,6,7,8,9,10)
    for (numero in numeros){
        val resultado = numero * 2
        println("El doble de $numero es $resultado")
    }
}