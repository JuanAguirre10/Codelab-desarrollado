package codelab

fun pruebaDesafio() {
    println("=== DESAFÍO DEL CODELAB ===\n")

    val concierto = EventoConEntradas(
        "Concierto de Rock",
        "Gran concierto con las mejores bandas",
        100
    )

    // Simular ventas
    concierto.venderEntrada(TipoEntrada.GENERAL, 30)
    concierto.venderEntrada(TipoEntrada.VIP, 15)
    concierto.venderEntrada(TipoEntrada.ESTUDIANTE, 25)

    // Intentar vender más de la capacidad
    concierto.venderEntrada(TipoEntrada.GENERAL, 50) // Debería fallar

    println("\n" + concierto.mostrarResumen())
}

fun main() {
    // Ejercicio original del codelab
    println("=== EJERCICIO ORIGINAL ===")
    val evento1 = Evento("Conferencia de Kotlin", "Aprende sobre programación en Kotlin")
    val evento2 = Evento("Meetup de Desarrolladores")

    evento1.addAttendee()
    evento1.addAttendee()
    evento1.addAttendee()

    evento2.addAttendee()
    evento2.addAttendee()

    println(evento1.summary())
    println()
    println(evento2.summary())
    println()

    // Desafío
    pruebaDesafio()
}