fun main(){

    println("Ingrese el primer numero: ")
    val num1 = readLine()!!.toInt()

    println("Ingrese el segundo numero: ")
    val num2 = readLine()!!.toInt()

    if(num1==num2){
        println("Los numeros son iguales")
    }
    else if (num1>num2){
        println("El numero mayor es $num1")
    }
    else{
        println("El numero mayor es $num2")
    }
}