public class Calculadora {

	// Declaramos el método nativo (sin cuerpo)
	public native int sumar(int a, int b);

	// Cargamos la librería compilada
	// En Linux / Android .so, en Windows .dll
	static {
		System.loadLibrary("nativa");
	}

	public static void main(String[] args) {

		Calculadora calc = new Calculadora();

		int resultado = calc.sumar(10, 20);

		System.out.println("Resultado desde C: " + resultado);
	}
}

