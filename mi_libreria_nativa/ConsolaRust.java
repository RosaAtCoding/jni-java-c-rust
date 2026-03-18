public class ConsolaRust {
    public native String pedirDatosEnRust(String prompt);

    static {
        // En Linux se llamará librust_nativa.so, en Windows rust_nativa.dll
        System.loadLibrary("rust_nativa");
    }

    public static void main(String[] args) {
        ConsolaRust app = new ConsolaRust();
        String respuesta = app.pedirDatosEnRust("Dime algo desde Rust: ");
        System.out.println("Java recibió: " + respuesta);
    }
}

