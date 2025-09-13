package com.example.analisis_calificaciones
fun main() {
    val analizador = AnalizadorCalificaciones()

    println("Ingresa 7 calificaciones:")
    var contador = 1
    while (contador <= 7) {
        print("Calificacion #$contador: ")
        val entrada = readln().toFloatOrNull()
        if (entrada != null) {
            analizador.agregarCalificacion(entrada)
            contador++
        } else {
            println(" Entrada invalida. Intenta de nuevo.")
        }
    }

    println("\n Resultados del analisis:")
    println("Promedio final: ${analizador.calcularPromedio()}")
    println("Materias aprobadas: ${analizador.contarAprobadas()}")
    println("Materias reprobadas: ${analizador.contarReprobadas()}")
    println("Calificacion mas alta: ${analizador.obtenerCalificacionMaxima()}")
    println("Calificacion mas baja: ${analizador.obtenerCalificacionMinima()}")
}
