package acuario

import kotlin.math.PI

// Clase base llamada Acuario
open class Acuario(
    // Propiedades con valores por defecto: largo, ancho y alto en centímetros
    open var largo: Int = 100,
    open var ancho: Int = 20,
    open var alto: Int = 40
) {
    // Bloque init se ejecuta al crear una instancia, imprime un mensaje
    init {
        println("inicializando acuario")
    }

    // Propiedad calculada volumen (en litros), con getter y setter
    // El volumen se calcula como (ancho * alto * largo) / 1000 para convertir de cm³ a litros
    open var volumen: Int
        get() = ancho * alto * largo / 1000
        set(valor) {
            // Ajusta la altura (alto) para que el volumen coincida con el valor dado
            // Considerando ancho y largo fijos
            alto = (valor * 1000) / (ancho * largo)
        }

    // Propiedad para describir la forma del acuario (solo lectura)
    open val forma: String = "rectángulo"

    // Propiedad calculada para la cantidad de agua (en litros)
    // Calcula el 90% del volumen total, simulando que no se llena completamente
    open var agua: Double = 0.0
        get() = volumen * 0.9

    // Constructor secundario que permite crear un acuario basado en el número de peces
    constructor(numeroDePeces: Int) : this() {
        // Calcula el volumen necesario: 2000 cm³ por pez + 10% extra
        val tanque = numeroDePeces * 2000 * 1.1
        // Ajusta la altura para ese volumen, considerando ancho y largo por defecto
        alto = (tanque / (largo * ancho)).toInt()
    }

    // Función para imprimir las características del acuario
    fun imprimirTamano() {
        println(forma)  // Imprime la forma del acuario
        println("Ancho: $ancho cm Largo: $largo cm Alto: $alto cm")  // Dimensiones
        // Volumen, agua contenida y porcentaje de llenado
        println("Volumen: $volumen l Agua: $agua l (${agua / volumen * 100.0}% lleno)")
        println("—")  // Línea separadora
    }
}

// Subclase llamada TanqueTorre, que representa un acuario cilíndrico (una torre)
class TanqueTorre(
    override var alto: Int,   // Altura del tanque
    var diametro: Int        // Diámetro del cilindro
) : Acuario(alto = alto, ancho = diametro, largo = diametro) {
    // Esta clase redefine el volumen para un cilindro

    override var volumen: Int
        // El volumen de un cilindro se calcula como área de base * altura
        // Área base es π * radio * radio, con radio = diámetro / 2
        // Se convierte de cm³ a litros dividiendo entre 1000
        get() = ((ancho / 2.0) * (largo / 2.0) * alto / 1000.0 * PI).toInt()
        set(valor) {
            // Ajusta la altura para que el volumen coincida con el valor dado
            alto = ((valor * 1000.0 / PI) / ((ancho / 2.0) * (largo / 2.0))).toInt()
        }

    // El agua se calcula como el 80% del volumen (menos que en el acuario rectangular)
    override var agua: Double = volumen * 0.8

    //constructor secundario por peces, open/override, subclase TanqueTorre y PI

    // La forma se redefine para esta clase como "cilindro"
    override val forma: String = "cilindro"
}

