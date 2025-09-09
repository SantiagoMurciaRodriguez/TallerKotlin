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

    // Crear matriz
    val matriz = Array(n) { IntArray(n) }

    var num = 1
    var minF = 0
    var maxF = n - 1
    var minC = 0
    var maxC = n - 1

    while (num <= n * n) {
        // Llenar columna izquierda de arriba hacia abajo
        for (i in minF..maxF) {
            matriz[i][minC] = num++
        }
        minC++

        // Llenar fila inferior de izquierda a derecha
        for (j in minC..maxC) {
            matriz[maxF][j] = num++
        }
        maxF--

        // Llenar columna derecha de abajo hacia arriba
        for (i in maxF downTo minF) {
            matriz[i][maxC] = num++
        }
        maxC--

        // Llenar fila superior de derecha a izquierda
        for (j in maxC downTo minC) {
            matriz[minF][j] = num++
        }
        minF++
    }

    // Mostrar matriz
    println("\nMatriz generada:")
    for (i in 0 until n) {
        for (j in 0 until n) {
            print("${matriz[i][j]} ")
        }
        println()
    }
}