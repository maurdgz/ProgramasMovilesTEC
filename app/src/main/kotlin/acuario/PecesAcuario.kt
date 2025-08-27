package acuario

// Clase abstracta Pez: no se puede instanciar directamente
// Define una propiedad abstracta color que deben implementar las subclases
abstract class Pez {
    abstract val color: String
}

// Interfaz AccionPez: define un contrato que obliga a implementar la función comer()
interface AccionPez {
    fun comer()
}

// Clase Tiburon que hereda de Pez e implementa la interfaz AccionPez
class Tiburon : Pez(), AccionPez {
    // Define el color del tiburón como "gris"
    override val color: String = "gris"

    // Implementa la acción comer() específica del tiburón
    override fun comer() {
        println("cazar y comer peces")
    }
}

// Clase PezPayaso que también hereda de Pez e implementa AccionPez
class PezPayaso : Pez(), AccionPez {
    // Define el color del pez payaso como "dorado"
    override val color: String = "dorado"

    
    //Implementación de clases abstractas e Implementación de Interfaces.

    // Implementa la acción comer() del pez payaso
    override fun comer() {
        println("comer algas")
    }
}
 