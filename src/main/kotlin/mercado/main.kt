package mercado

fun construirMercado(){
    val mercado1=Mercado()
    mercado1.imprimirDatos()

    val mercado2=Mercado("Mercado Modelo",15, abierto = true)

    val mercadoVirtual=Mercado.MercadoOnline("Tienda Virtual", servidores = 5)
    mercadoVirtual.imprimirDatos()
}

fun crearProductos(){
    val manzana=Fruta()
    val pollo=Carne()

    println("Producto: ${manzana.nombre}, Precio: ${manzana.precio}")
    manzana.vender()

    println("Producto: ${pollo.nombre}, Precio: ${pollo.precio}")
    pollo.vender()
}

fun main(){
    construirMercado()
    crearProductos()
}