fun main() {

    println("Escribe un código en kotlin que sume tres números y muestre el resultado utilizando métodos.")

    println("Ingrese el primer numero:")
    val a = readLine()!!.toInt()

    println("Ingrese el segundo numero:")
    val b = readLine()!!.toInt()

    println("Ingrese el tercer numero:")
    val c = readLine()!!.toInt()


    println(a.plus(b).plus(c))

}
