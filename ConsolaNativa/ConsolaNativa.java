public class ConsolaNativa {

	// Definimos el método nativo
	// que devolverá lo que el usuario escriba
	public native String pedirDatosEnC(String mensajePrompt);

	static {
		System.loadLibrary("nativa_input");
	}

	public static void main(String[] args) {
		ConsolaNativa app = new ConsolaNativa();

		System.out.println("Iniciando llamada a C...");

		// Llamamos a C y
		// guardamos el resultado en una variable de Java
		String respuesta = app.pedirDatosEnC("Escribe algo en la consola de C: ");

		System.out.println("Java recibió este mensaje: " + respuesta);
	}
}

