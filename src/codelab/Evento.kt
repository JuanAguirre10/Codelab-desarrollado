package codelab

class Evento(val titulo: String, val descripcion: String? = null) {

    var attendeeCount = 0
        private set

    fun addAttendee() {
        attendeeCount++
    }

    fun summary(): String {
        val descripcionTexto = if (descripcion.isNullOrBlank()) {
            "Sin descripción adicional"
        } else {
            descripcion
        }

        return "Evento: $titulo\n" +
                "Descripción: $descripcionTexto\n" +
                "Asistentes: $attendeeCount"
    }
}