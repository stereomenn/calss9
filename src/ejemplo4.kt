class cuentaBancaria(val titular:String) {
    private
        var saldoInterno:Double = 0.0

    var saldo: Double
        get() = saldoInterno
        set(valor) {
            if (valor >=0){
            saldoInterno = valor
            }else{
            println("Error, vuelva a interarlo")
            }
        }
    fun depositar(cantidad:Double){
        saldo += cantidad
    }
}

fun main(){
    val cuenta = cuentaBancaria("Jesus Espinoza")
    cuenta.depositar(100.0)
    println("Saldo: ${cuenta.saldo} ${cuenta.titular}")
}