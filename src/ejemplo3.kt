class Estudiante(val nombre:String,val edad:Int, val carrera:String){
    init {
        println("Se creo los datos de alumno: $nombre")
    }
    fun mostrar(){
        println("Alumno: $nombre , edad: $edad , cursa la carrera: $carrera")
    }
}

fun main() {
    val e1 = Estudiante("Jesus Espinoza", 21, "Ing. Software")
    e1.mostrar()
}