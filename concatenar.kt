fun concatenar(nombre: String,apellido:String, edad: Int):String{
    return "Hola,$nombre $apellido, tienes $edad años"
}
fun main(){
    val mensaje = concatenar("Oliver Santiago","Prada Gomez", 31)
    println(mensaje)
}