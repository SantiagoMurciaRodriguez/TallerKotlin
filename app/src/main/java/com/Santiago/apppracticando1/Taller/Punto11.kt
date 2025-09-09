package com.Santiago.apppracticando1.Taller

import java.util.Scanner

fun main() {
    val scanner = Scanner(System.`in`)
    val empleados = mutableListOf<Empleado>()

    print("Ingrese el número de empleados: ")
    val n = scanner.nextInt()

    for (i in 1..n) {
        println("\nEmpleado #$i")
        var codigo: Int
        do {
            print("Ingrese el código del empleado (1..100): ")
            codigo = scanner.nextInt()
            if (codigo !in 1..100) println("Código fuera de rango.")
        } while (codigo !in 1..100)

        print("Ingrese las horas normales trabajadas: ")
        val horasNormales = scanner.nextInt()

        print("Ingrese las horas de sobre tiempo trabajadas: ")
        val horasSobretiempo = scanner.nextInt()

        empleados.add(Empleado(codigo, horasNormales, horasSobretiempo))
    }

    println("\nINFORME DE EMPLEADOS - LA HUELGA S.A.")
    println("---------------------------------------------------------------")
    println("Código | Horas Normales | $ Normales | Horas S/T | $ S/T    | Total $")
    println("---------------------------------------------------------------")

    for (emp in empleados) {
        val pagoNormal = emp.horasNormales * 2350
        val pagoSobretiempo = emp.horasSobretiempo * 3500
        val total = pagoNormal + pagoSobretiempo

        println("%6d | %13d | %10d | %9d | %8d | %7d".format(
            emp.codigo, emp.horasNormales, pagoNormal,
            emp.horasSobretiempo, pagoSobretiempo, total
        ))
    }
}

data class Empleado(
    val codigo: Int,
    val horasNormales: Int,
    val horasSobretiempo: Int
)