package com.restaurante.modelo

/**
 * Clase que representa un consumo en la mesa, asociando un ítem del menú con una cantidad específica.
 *
 * Aplica el principio de COMPOSICIÓN al encapsular una referencia al objeto [ItemMenu].
 *
 * @property itemMenu El producto del menú seleccionado.
 * @property cantidad La cantidad de unidades pedidas por los clientes en la mesa.
 */
class ItemMesa(
    val itemMenu: ItemMenu,
    var cantidad: Int
) {
    /**
     * Calcula el subtotal del consumo correspondiente a este producto en la mesa.
     *
     * Lógica matemática: Multiplica el precio unitario del platillo [ItemMenu.precio]
     * por el número total de unidades solicitadas [cantidad].
     *
     * @return El monto del subtotal como un valor entero.
     */
    fun calcularSubtotal(): Int {
        // Subtotal = Precio Unitario * Cantidad solicitada
        return itemMenu.precio * cantidad
    }
}
