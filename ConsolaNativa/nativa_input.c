#include <jni.h>
#include <stdio.h>
#include <string.h>
#include "ConsolaNativa.h"

JNIEXPORT jstring JNICALL Java_ConsolaNativa_pedirDatosEnC(JNIEnv *env, jobject obj, jstring prompt) {
	printf("Entrando en C...");

	char buffer[256];

	// 1. Convertir el String de Java (jstring) a un char* de C para imprimirlo
	const char *prompt_c = (*env)->GetStringUTFChars(env, prompt, NULL);

	printf("%s", prompt_c);

	fflush(stdout); // Asegura que el mensaje se vea antes de pedir el dato

	// 2. Leer la entrada del usuario desde la consola (Standard Input)
	if (fgets(buffer, sizeof(buffer), stdin) != NULL) {
		// Eliminar el salto de línea que captura fgets al final
		buffer[strcspn(buffer, "\n")] = 0;
	}

	// 3. Liberar la memoria del prompt de Java
	(*env)->ReleaseStringUTFChars(env, prompt, prompt_c);

	// 4. Convertir el buffer de C a un jstring de Java para devolverlo
	printf("Devolviendo ingresado a Java....");
	return (*env)->NewStringUTF(env, buffer);
}

