package com.restaurante.modelo

/**
 * Clase que gestiona la cuenta global de una mesa en el restaurante.
 *
 * Acumula todos los consumos ([ItemMesa]) realizados y controla la aplicación de la propina sugerida.
 *
 * @property items Lista mutable de consumos registrados en la mesa.
 * @property aceptaPropina Booleano que indica si el cliente acepta incluir el 10% de propina sugerida.
 */
class CuentaMesa(
    val items: MutableList<ItemMesa> = mutableListOf(),
    var aceptaPropina: Boolean = true
) {
    /**
     * Agrega una orden de consumo ([ItemMesa]) a la lista de consumo de la mesa.
     *
     * @param item Objeto ItemMesa a registrar.
     */
    fun agregarItem(item: ItemMesa) {
        items.add(item)
    }

    /**
     * Sobrecarga de método que permite registrar un consumo creando internamente el [ItemMesa].
     *
     * @param itemMenu Producto seleccionado del menú.
     * @param cantidad Cantidad de unidades solicitadas.
     */
    fun agregarItem(itemMenu: ItemMenu, cantidad: Int) {
        items.add(ItemMesa(itemMenu, cantidad))
    }

    /**
     * Calcula el costo total de la comida consumida sin considerar la propina.
     *
     * Lógica matemática: Suma iterativa de los subtotales de cada ítem de la lista.
     *
     * @return Suma total de subtotales en valor entero.
     */
    fun calcularTotalSinPropina(): Int {
        // Itera sobre la lista 'items' y suma la función calcularSubtotal() de cada consumo
        return items.sumOf { consumo -> consumo.calcularSubtotal() }
    }

    /**
     * Calcula el monto correspondiente a la propina sugerida (10%).
     *
     * Lógica matemática: Si 'aceptaPropina' es true, calcula el 10% (multiplica por 0.10)
     * sobre el total sin propina. Si es false, retorna 0.
     *
     * @return El monto de la propina redondeado a valor entero o 0.
     */
    fun calcularPropina(): Int {
        // Si el cliente rechaza la propina, el valor es cero
        if (!aceptaPropina) {
            return 0
        }

        // Se obtiene el total neto y se aplica el 10%
        val totalNeto = calcularTotalSinPropina()
        return (totalNeto * 0.10).toInt()
    }

    /**
     * Calcula el valor total definitivo a pagar por la mesa.
     *
     * Lógica matemática: Suma del total sin propina más el monto calculado de la propina.
     *
     * @return Total a pagar en número entero.
     */
    fun calcularTotalConPropina(): Int {
        return calcularTotalSinPropina() + calcularPropina()
    }
}
