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

    val matriz = Array(n) { IntArray(n) }
    var num = 1

    for (i in 0 until n) {
        if (i % 2 == 0) {
            // Filas pares: izquierda a derecha
            for (j in 0 until n) {
                matriz[i][j] = num++
            }
        } else {
            // Filas impares: derecha a izquierda
            for (j in (n - 1) downTo 0) {
                matriz[i][j] = num++
            }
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