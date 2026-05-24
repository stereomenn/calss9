class Persona{
    var nombre:String=""
    var edad:Int=0

    fun presentar(){
        println("Me llamo: $nombre y tengo $edad anios")
    }
}

fun main(){
    val p1 = Persona()
    p1.nombre="Maria"
    p1.edad=25
    p1.presentar()
}