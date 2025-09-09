package com.Santiago.apppracticando1.Taller
import java.util.Scanner

fun main() {
    val scanner = Scanner(System.`in`)
    print("Ingrese el orden de la matriz (P): ")
    val p = scanner.nextInt()

    // Leer la matriz
    val matriz = Array(p) { IntArray(p) }
    println("Ingrese los elementos de la matriz:")
    for (i in 0 until p) {
        for (j in 0 until p) {
            print("Elemento [$i][$j]: ")
            matriz[i][j] = scanner.nextInt()
        }
    }

    println("\nDiagonal Principal:")
    for (i in 0 until p) {
        print("${matriz[i][i]} ")
    }
    println("\nDiagonal Secundaria:")
    for (i in 0 until p) {
        print("${matriz[i][p - 1 - i]} ")
    }

    println("\nTriangular Superior:")
    for (i in 0 until p) {
        for (j in i + 1 until p) {
            print("${matriz[i][j]} ")
        }
    }

    println("\nTriangular Inferior:")
    for (i in 1 until p) {
        for (j in 0 until i) {
            print("${matriz[i][j]} ")
        }
    }
}