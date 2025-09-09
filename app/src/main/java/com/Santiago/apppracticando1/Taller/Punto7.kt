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

    // Leer la matriz como MutableList
    val matriz = MutableList(n) { MutableList(m) { 0.0 } }
    println("Ingrese los elementos de la matriz:")
    for (i in 0 until n) {
        for (j in 0 until m) {
            print("Elemento [$i][$j]: ")
            matriz[i][j] = scanner.nextDouble()
        }
    }
    println("\nMatriz original:")
    mostrarMatriz(matriz)

    // a) Eliminar la fila x
    var x: Int
    do {
        print("Ingrese el índice de la fila a eliminar (0 a ${matriz.size - 1}): ")
        x = scanner.nextInt()
        if (x !in 0 until matriz.size) println("Índice fuera de rango.")
    } while (x !in 0 until matriz.size)
    matriz.removeAt(x)
    println("\nMatriz después de eliminar la fila $x:")
    mostrarMatriz(matriz)

    // b) Eliminar la columna y
    var y: Int
    do {
        print("Ingrese el índice de la columna a eliminar (0 a ${matriz[0].size - 1}): ")
        y = scanner.nextInt()
        if (y !in 0 until matriz[0].size) println("Índice fuera de rango.")
    } while (y !in 0 until matriz[0].size)
    for (fila in matriz) {
        fila.removeAt(y)
    }
    println("\nMatriz después de eliminar la columna $y:")
    mostrarMatriz(matriz)

    // c) Insertar una nueva fila en x
    var xInsert: Int
    do {
        print("Ingrese el índice donde insertar la nueva fila (0 a ${matriz.size}): ")
        xInsert = scanner.nextInt()
        if (xInsert !in 0..matriz.size) println("Índice fuera de rango.")
    } while (xInsert !in 0..matriz.size)
    val nuevaFila = MutableList(matriz[0].size) { 0.0 }
    println("Ingrese los elementos de la nueva fila:")
    for (j in 0 until nuevaFila.size) {
        print("Nuevo elemento [${xInsert}][$j]: ")
        nuevaFila[j] = scanner.nextDouble()
    }
    matriz.add(xInsert, nuevaFila)
    println("\nMatriz después de insertar nueva fila en $xInsert:")
    mostrarMatriz(matriz)

    // d) Insertar una nueva columna en y
    var yInsert: Int
    do {
        print("Ingrese el índice donde insertar la nueva columna (0 a ${matriz[0].size}): ")
        yInsert = scanner.nextInt()
        if (yInsert !in 0..matriz[0].size) println("Índice fuera de rango.")
    } while (yInsert !in 0..matriz[0].size)
    println("Ingrese los elementos de la nueva columna:")
    for (i in 0 until matriz.size) {
        print("Nuevo elemento [$i][$yInsert]: ")
        val nuevoValor = scanner.nextDouble()
        matriz[i].add(yInsert, nuevoValor)
    }
    println("\nMatriz después de insertar nueva columna en $yInsert:")
    mostrarMatriz(matriz)
}

fun mostrarMatriz(matriz: List<List<Double>>) {
    for (fila in matriz) {
        for (elemento in fila) {
            print("%.2f ".format(elemento))
        }
        println()
    }
}