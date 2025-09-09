package com.Santiago.apppracticando1.Taller

import java.util.Scanner

fun main() {
    val scanner = Scanner(System.`in`)
    var n: Int

    // Leer y validar N
    do {
        print("Ingrese el valor de N (impar y mayor a 3): ")
        n = scanner.nextInt()
        if (n % 2 == 0 || n <= 3) println("N debe ser impar y mayor que 3.")
    } while (n % 2 == 0 || n <= 3)

    val matriz = Array(n) { IntArray(n) { 1 } }
    val centro = n / 2

    // Cambiar a 0 el cuadro central (de tamaño 3x3)
    for (i in centro - 1 .. centro + 1) {
        for (j in centro - 1 .. centro + 1) {
            matriz[i][j] = 0
        }
    }

    // Mostrar la matriz
    println("\nMatriz generada:")
    for (i in 0 until n) {
        for (j in 0 until n) {
            print("${matriz[i][j]} ")
        }
        println()
    }
}