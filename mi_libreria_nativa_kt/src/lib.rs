use jni::JNIEnv;
use jni::objects::JClass;
use jni::sys::jstring;

#[unsafe(no_mangle)]
pub extern "system" fn Java_RustBridge_saludoDesdeRust(
    env: JNIEnv,
    _class: JClass,
) -> jstring {
    let mensaje = "¡Hola desde Rust! 🦀 Tu código Kotlin es veloz.";
    let output = env.new_string(mensaje).expect("No se pudo crear el String");
    output.into_raw()
}
