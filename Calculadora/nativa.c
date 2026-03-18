#include <jni.h>
#include "Calculadora.h"

JNIEXPORT jint JNICALL Java_Calculadora_sumar(JNIEnv *env, jobject obj, jint a, jint b) {
	return a + b;
}
