package codelab

fun main() {
    // Evento con descripción
    val evento1 = Evento("Conferencia de Kotlin", "Aprende sobre programación en Kotlin")

    // Evento sin descripción
    val evento2 = Evento("Meetup de Desarrolladores")

    // Agregar asistentes
    evento1.addAttendee()
    evento1.addAttendee()
    evento1.addAttendee()

    evento2.addAttendee()
    evento2.addAttendee()

    // Mostrar resúmenes
    println("=== EVENTOS ===")
    println(evento1.summary())
    println()
    println(evento2.summary())
}