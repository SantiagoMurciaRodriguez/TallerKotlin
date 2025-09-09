package com.Santiago.apppracticando1.Taller

import java.util.Scanner

fun main() {
    val scanner = Scanner(System.`in`)
    var n: Int
    var m: Int

    // Leer y validar N
    do {
        print("Ingrese el número de filas (N > 0): ")
        n = scanner.nextInt()
        if (n <= 0) println("N debe ser mayor que cero.")
    } while (n <= 0)

    // Leer y validar M
    do {
        print("Ingrese el número de columnas (M > 0): ")
        m = scanner.nextInt()
        if (m <= 0) println("M debe ser mayor que cero.")
    } while (m <= 0)

    // Leer las dos matrices
    val matrizA = Array(n) { DoubleArray(m) }
    val matrizB = Array(n) { DoubleArray(m) }

    println("Ingrese los elementos de la primera matriz:")
    for (i in 0 until n) {
        for (j in 0 until m) {
            print("A[$i][$j]: ")
            matrizA[i][j] = scanner.nextDouble()
        }
    }

    println("Ingrese los elementos de la segunda matriz:")
    for (i in 0 until n) {
        for (j in 0 until m) {
            print("B[$i][$j]: ")
            matrizB[i][j] = scanner.nextDouble()
        }
    }

    // a) Suma de matrices
    val suma = Array(n) { DoubleArray(m) }
    for (i in 0 until n) {
        for (j in 0 until m) {
            suma[i][j] = matrizA[i][j] + matrizB[i][j]
        }
    }

    // b) Multiplicación elemento a elemento
    val multiplicacion = Array(n) { DoubleArray(m) }
    for (i in 0 until n) {
        for (j in 0 until m) {
            multiplicacion[i][j] = matrizA[i][j] * matrizB[i][j]
        }
    }

    // Mostrar resultados
    println("\nMatriz suma:")
    mostrarMatriz(suma)

    println("\nMatriz multiplicación elemento a elemento:")
    mostrarMatriz(multiplicacion)
}

fun mostrarMatriz(matriz: Array<DoubleArray>) {
    for (fila in matriz) {
        for (elemento in fila) {
            print("%.2f ".format(elemento))
        }
        println()
    }
}