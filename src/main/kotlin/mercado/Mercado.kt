package mercado

import kotlin.math.roundToInt

open class Mercado(open var nombre:String="Mercado Central",open var puestos: Int=10) {
    open var capacidad: Int =puestos*100
    open val tipo: String="tradicional"

    open var productosDisponibles: Int=2
        get()=(capacidad*0.8).roundToInt()
    constructor(nombre: String,puestos: Int,abierto: Boolean):this(nombre,puestos){
        if(abierto) println("El mercado $nombre está abierto con $puestos puestos.")
        else println("El mercado $nombre está cerrado.")
    }
    init{
        println("Inicializando mercado: $nombre con $puestos puestos")
    }

    class MercadoOnline(override var nombre:String,val servidores: Int): Mercado(nombre, puestos = 1){
        override var capacidad: Int=servidores*1000
        override val tipo:String="virtual"
        override var productosDisponibles:Int=capacidad*95/100
    }

    fun imprimirDatos(){
        println("Mercado: $nombre ($tipo)")
        println("Puestos: $puestos, Capacidad: $capacidad productos")
        println("Disponibles: $productosDisponibles productos\\n")
    }
}