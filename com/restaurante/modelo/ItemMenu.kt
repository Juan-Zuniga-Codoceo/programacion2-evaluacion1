package com.restaurante.modelo

/**
 * Clase de datos que representa un producto individual disponible en el menú del restaurante.
 *
 * Se utiliza una 'data class' en Kotlin para obtener automáticamente métodos de utilidad
 * como toString(), equals(), hashCode() y copy().
 *
 * @property nombre Nombre descriptivo del platillo o bebida.
 * @property precio Precio unitario del producto expresado en valor entero (CLP).
 */
data class ItemMenu(
    val nombre: String,
    val precio: Int
)
