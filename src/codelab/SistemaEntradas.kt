package codelab

// Enum para tipos de entrada
enum class TipoEntrada(val precio: Double) {
    GENERAL(50.0),
    VIP(150.0),
    ESTUDIANTE(25.0)
}

// Clase para manejar entradas
class SistemaEntradas(val capacidadMaxima: Int) {
    private var entradasVendidas = 0
    private val ventasPorTipo = mutableMapOf<TipoEntrada, Int>()

    init {
        // Inicializar contadores
        TipoEntrada.values().forEach { tipo ->
            ventasPorTipo[tipo] = 0
        }
    }

    fun venderEntrada(tipo: TipoEntrada, cantidad: Int = 1): Boolean {
        return if (entradasVendidas + cantidad <= capacidadMaxima) {
            entradasVendidas += cantidad
            ventasPorTipo[tipo] = ventasPorTipo[tipo]!! + cantidad
            println("✅ Se vendieron $cantidad entrada(s) ${tipo.name}")
            true
        } else {
            val disponibles = capacidadMaxima - entradasVendidas
            println("❌ No hay suficientes entradas. Disponibles: $disponibles")
            false
        }
    }

    fun obtenerIngresosTotales(): Double {
        var total = 0.0
        ventasPorTipo.forEach { (tipo, cantidad) ->
            total += tipo.precio * cantidad
        }
        return total
    }

    fun mostrarReporte(): String {
        val reporte = StringBuilder()
        reporte.append("=== REPORTE DE VENTAS ===\n")
        reporte.append("Capacidad máxima: $capacidadMaxima\n")
        reporte.append("Entradas vendidas: $entradasVendidas\n")
        reporte.append("Entradas disponibles: ${capacidadMaxima - entradasVendidas}\n")
        reporte.append("\nVentas por tipo:\n")

        ventasPorTipo.forEach { (tipo, cantidad) ->
            val ingresos = tipo.precio * cantidad
            reporte.append("- ${tipo.name}: $cantidad entradas ($$ingresos)\n")
        }

        reporte.append("\nIngresos totales: $${obtenerIngresosTotales()}")
        return reporte.toString()
    }

    val estaLleno: Boolean
        get() = entradasVendidas >= capacidadMaxima

    val porcentajeOcupacion: Double
        get() = (entradasVendidas.toDouble() / capacidadMaxima) * 100
}

// Clase mejorada Evento que usa el sistema de entradas
class EventoConEntradas(
    val titulo: String,
    val descripcion: String? = null,
    capacidadMaxima: Int
) {
    val sistemaEntradas = SistemaEntradas(capacidadMaxima)

    fun venderEntrada(tipo: TipoEntrada, cantidad: Int = 1) {
        sistemaEntradas.venderEntrada(tipo, cantidad)
    }

    fun mostrarResumen(): String {
        val descripcionTexto = descripcion ?: "Sin descripción adicional"

        return "EVENTO: $titulo\n" +
                "Descripción: $descripcionTexto\n" +
                "Ocupación: ${String.format("%.1f", sistemaEntradas.porcentajeOcupacion)}%\n" +
                "Estado: ${if (sistemaEntradas.estaLleno) "AGOTADO" else "Disponible"}\n" +
                sistemaEntradas.mostrarReporte()
    }
}