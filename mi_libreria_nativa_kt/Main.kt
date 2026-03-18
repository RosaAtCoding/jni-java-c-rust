// Importamos la anotación para asegurar compatibilidad con JNI
class RustBridge {
    companion object {
        @JvmStatic
        external fun saludoDesdeRust(): String
    }
}

fun main() {
    // Cargamos la librería (sin el prefijo 'lib' ni la extensión '.so')
    System.loadLibrary("mi_libreria_nativa_kt")

    println("--- Iniciando Kotlin ---")
    val mensaje = RustBridge.saludoDesdeRust()
    println("Respuesta recibida: $mensaje")
}
