fun main() {

    println("Ingrese un número:")
    val numero = readLine()!!.toInt()

    when {
        numero < 0 -> println("El número es Negativo")
        numero == 0 -> println("El número es Cero")
        numero > 0 -> println("El número es Positivo")
    }

}