use jni::JNIEnv;
use jni::objects::{JClass, JString};
use jni::sys::jstring;
use std::io::{self, Write};

#[unsafe(no_mangle)]
pub extern "system" fn Java_ConsolaRust_pedirDatosEnRust<'local>(
	mut env: JNIEnv<'local>,
	_class: JClass<'local>,
	prompt: JString<'local>,
) -> jstring{
	// 1. Convertir el String de Java a Rust de forma segura
	let prompt_rust: String = env.get_string(&prompt).expect("No se pudo leer el prompt").into();

	print!("{}", prompt_rust);
	io::stdout().flush().unwrap();

	// 2. Leer la entrada del usuario
	let mut input = String::new();
	io::stdin().read_line(&mut input).expect("Error al leer");

	// 3. Devolver el String a Java (limpiando el salto de línea
	let output = env.new_string(input.trim()).expect("No se pudo crear el String de Java");

	output.into_raw()
}
