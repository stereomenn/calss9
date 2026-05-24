fun saludar(){
    println("Buenos dias")
}

fun sum(a: Int, b: Int): Int {
    return a + b
}

fun main(){
    saludar()
    val res= sum(5,3)
    println("res = $res")
}