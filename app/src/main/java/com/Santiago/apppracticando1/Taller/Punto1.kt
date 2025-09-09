package com.Santiago.apppracticando1.Taller

fun main() {
    print("Ingrese número de filas (M): ")
    val m = readLine()!!.toInt()
    print("Ingrese número de columnas (N): ")
    val n = readLine()!!.toInt()

    // Declarar matriz
    val matriz = Array(m) { IntArray(n) }

    // Leer datos de la matriz
    println("Ingrese los elementos de la matriz:")
    for (i in 0 until m) {
        for (j in 0 until n) {
            print("Elemento [$i][$j]: ")
            matriz[i][j] = readLine()!!.toInt()
        }
    }

    // Leer número K
    print("Ingrese el número K para multiplicar: ")
    val k = readLine()!!.toInt()

    // Multiplicar cada elemento de la matriz por K
    val resultado = Array(m) { IntArray(n) }
    for (i in 0 until m) {
        for (j in 0 until n) {
            resultado[i][j] = matriz[i][j] * k
        }
    }

    // Mostrar la matriz resultante
    println("\nMatriz resultante:")
    for (i in 0 until m) {
        for (j in 0 until n) {
            print("${resultado[i][j]} \t")
        }
        println()
    }
}
