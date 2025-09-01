package mercado

abstract  class Producto{
    abstract val nombre:String
    abstract val precio:Double
}

interface AccionProducto{
    fun vender()
}

class Fruta: Producto(),AccionProducto{
    override val nombre ="Manzana"
    override val precio=2.5

    override fun vender(){
        println("Vendiendo fruta: $nombre a S/$precio el kilo")
    }
}

class Carne: Producto(),AccionProducto{
    override val nombre="Pollo"
    override val precio=8.0

    override fun vender(){
        println("Vendiendo carne: $nombre a S/$precio el kilo")
    }
}