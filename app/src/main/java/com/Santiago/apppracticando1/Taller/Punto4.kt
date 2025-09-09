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

    // Crear y llenar la matriz
    val matriz = Array(n) { DoubleArray(m) }
    var sumaTotal = 0.0
    println("Ingrese los ${n * m} números:")
    for (i in 0 until n) {
        for (j in 0 until m) {
            print("Elemento [$i][$j]: ")
            matriz[i][j] = scanner.nextDouble()
            sumaTotal += matriz[i][j]
        }
    }

    // a) ¿Es cuadrada?
    println("\n¿La matriz es cuadrada? ${if (n == m) "Sí" else "No"}")

    // b) Promedio total
    val promedioTotal = sumaTotal / (n * m)
    println("Promedio de todos los números: %.2f".format(promedioTotal))

    // c) Promedio por fila
    println("\nPromedio por fila:")
    for (i in 0 until n) {
        var sumaFila = 0.0
        for (j in 0 until m) {
            sumaFila += matriz[i][j]
        }
        val promedioFila = sumaFila / m
        println("Fila $i: %.2f".format(promedioFila))
    }

    // d) Promedio por columna
    println("\nPromedio por columna:")
    for (j in 0 until m) {
        var sumaCol = 0.0
        for (i in 0 until n) {
            sumaCol += matriz[i][j]
        }
        val promedioCol = sumaCol / n
        println("Columna $j: %.2f".format(promedioCol))
    }
}