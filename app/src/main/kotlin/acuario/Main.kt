package acuario

// Función que crea varios acuarios con diferentes configuraciones y muestra su información
fun construirAcuario() {
    // Crear un acuario con valores por defecto y mostrar su tamaño
    val miAcuario = Acuario()
    miAcuario.imprimirTamano()

    // Cambiar la altura y mostrar nuevamente el tamaño
    miAcuario.alto = 60
    miAcuario.imprimirTamano()

    // Crear varios acuarios con diferentes parámetros y mostrar su tamaño
    val acuario1 = Acuario()
    acuario1.imprimirTamano()

    val acuario2 = Acuario(ancho = 25)
    acuario2.imprimirTamano()

    val acuario3 = Acuario(alto = 35, largo = 110)
    acuario3.imprimirTamano()

    val acuario4 = Acuario(ancho = 25, alto = 35, largo = 110)
    acuario4.imprimirTamano()

    // Crear un acuario ajustado para 29 peces usando el constructor secundario
    val acuario6 = Acuario(numeroDePeces = 29)
    acuario6.imprimirTamano()

    // Otro acuario para 29 peces, mostrar tamaño, cambiar volumen y mostrar nuevamente
    val acuario7 = Acuario(numeroDePeces = 29)
    acuario7.imprimirTamano()
    acuario7.volumen = 70  // Cambia el volumen, lo que ajusta la altura automáticamente
    acuario7.imprimirTamano()

    // Crear un acuario con dimensiones específicas y mostrar tamaño
    val acuario8 = Acuario(largo = 25, ancho = 25, alto = 40)
    acuario8.imprimirTamano()

    // Crear un tanque cilíndrico (TanqueTorre) y mostrar su tamaño
    val miTorre = TanqueTorre(diametro = 25, alto = 40)
    miTorre.imprimirTamano()
}

// Función para crear peces y mostrar su color y comportamiento de alimentación
fun crearPeces() {
    val tiburon = Tiburon()
    val payaso = PezPayaso()
    println("Tiburón color: ${tiburon.color}")
    tiburon.comer()  // Muestra acción del tiburón

    println("Pez payaso color: ${payaso.color}")
    payaso.comer()   // Muestra acción del pez payaso
}

// Ejemplo propio que utiliza lo aprendido: crea una lista de peces y un acuario ajustado para ellos
fun ejemploPropio() {
    val peces = listOf("tiburon", "payaso", "payaso", "payaso", "tiburon")
    // Crea un acuario para la cantidad de peces en la lista (5 peces)
    val tanque = Acuario(numeroDePeces = peces.size)
    println("Ejemplo propio -> peces: ${peces.size}, tanque estimado: ${tanque.volumen} l")
    tanque.imprimirTamano()
}

// Función principal que ejecuta las otras funciones para mostrar ejemplos
fun main() {
    construirAcuario()  // Construye y muestra diferentes acuarios
    crearPeces()        // Crea peces y muestra sus características
    ejemploPropio()     // Ejemplo propio con peces y tanque
}

