package com.Santiago.apppracticando1.Taller

import java.util.Scanner

fun main() {
    val scanner = Scanner(System.`in`)
    var n: Int

    // Leer y validar N
    do {
        print("Ingrese el orden de la matriz (N > 0): ")
        n = scanner.nextInt()
        if (n <= 0) println("N debe ser mayor que cero.")
    } while (n <= 0)

    // Leer la matriz
    val matriz = Array(n) { IntArray(n) }
    println("Ingrese los elementos de la matriz:")
    for (i in 0 until n) {
        for (j in 0 until n) {
            print("Elemento [$i][$j]: ")
            matriz[i][j] = scanner.nextInt()
        }
    }

    // Mostrar matriz original
    println("\nMatriz original:")
    mostrarMatriz(matriz)

    // Reemplazar en la misma matriz
    for (i in 0 until n) {
        for (j in 0 until n) {
            matriz[i][j] = if (matriz[i][j] < 0) 0 else 9
        }
    }

    // Mostrar matriz cambiada
    println("\nMatriz cambiada:")
    mostrarMatriz(matriz)
}

fun mostrarMatriz(matriz: Array<IntArray>) {
    for (fila in matriz) {
        for (elemento in fila) {
            print("$elemento ")
        }
        println()
    }
}