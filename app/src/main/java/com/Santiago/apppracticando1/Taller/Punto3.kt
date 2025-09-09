package com.Santiago.apppracticando1.Taller

import java.util.Scanner

fun main() {
    val scanner = Scanner(System.`in`)
    print("Ingrese el número de filas (A): ")
    val a = scanner.nextInt()
    print("Ingrese el número de columnas (B): ")
    val b = scanner.nextInt()

    // Leer la matriz original
    val matriz = Array(a) { IntArray(b) }
    println("Ingrese los elementos de la matriz:")
    for (i in 0 until a) {
        for (j in 0 until b) {
            print("Elemento [$i][$j]: ")
            matriz[i][j] = scanner.nextInt()
        }
    }

    // Calcular la transpuesta
    val transpuesta = Array(b) { IntArray(a) }
    for (i in 0 until a) {
        for (j in 0 until b) {
            transpuesta[j][i] = matriz[i][j]
        }
    }

    // Mostrar la matriz original
    println("\nMatriz original:")
    for (i in 0 until a) {
        for (j in 0 until b) {
            print("${matriz[i][j]} ")
        }
        println()
    }

    // Mostrar la matriz transpuesta
    println("\nMatriz transpuesta:")
    for (i in 0 until b) {
        for (j in 0 until a) {
            print("${transpuesta[i][j]} ")
        }
        println()
    }
}