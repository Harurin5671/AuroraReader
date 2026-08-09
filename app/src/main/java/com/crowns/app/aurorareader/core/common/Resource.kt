package com.crowns.app.aurorareader.core.common

/**
 * Clase sellada para representar el estado de una operación de datos.
 * Útil para manejar estados de Carga, Éxito y Error en la UI de forma estandarizada.
 */
sealed class Resource<T>(
    val data: T? = null,
    val message: String? = null
) {
    class Success<T>(data: T) : Resource<T>(data)
    class Error<T>(message: String, data: T? = null) : Resource<T>(data, message)
    class Loading<T>(data: T? = null) : Resource<T>(data)
}
