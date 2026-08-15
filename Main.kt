import com.restaurante.modelo.CuentaMesa
import com.restaurante.modelo.ItemMesa
import com.restaurante.modelo.ItemMenu

fun main() {
    println("=== DEMO LÓGICA DE NEGOCIO RESTAURANTE ===")

    // 1. Creación de productos del menú
    val cazuela = ItemMenu(nombre = "Cazuela de Vacuno", precio = 6500)
    val mechas = ItemMenu(nombre = "Carne Mechada con Puré", precio = 7200)
    val bebida = ItemMenu(nombre = "Bebida 350cc", precio = 1500)
    val pastel = ItemMenu(nombre = "Pastel de Choclo", precio = 8000)

    // 2. Creación de la cuenta de una mesa
    val cuentaMesa1 = CuentaMesa(aceptaPropina = true)

    // 3. Agregar consumos a la mesa
    cuentaMesa1.agregarItem(ItemMesa(itemMenu = cazuela, cantidad = 2))
    cuentaMesa1.agregarItem(ItemMesa(itemMenu = bebida, cantidad = 3))
    cuentaMesa1.agregarItem(pastel, cantidad = 1) // Usando método sobrecargado

    // 4. Mostrar detalle de consumos y subtotales
    println("\n--- Detalle de Consumos ---")
    for (item in cuentaMesa1.items) {
        println("${item.cantidad}x ${item.itemMenu.nombre} @ $${item.itemMenu.precio} c/u -> Subtotal: $${item.calcularSubtotal()}")
    }

    // 5. Cálculos de totales y propina (Con Propina = true)
    val totalSinPropina = cuentaMesa1.calcularTotalSinPropina()
    val propina = cuentaMesa1.calcularPropina()
    val totalConPropina = cuentaMesa1.calcularTotalConPropina()

    println("\n--- Resumen de Cuenta (Acepta Propina: ${cuentaMesa1.aceptaPropina}) ---")
    println("Total sin propina: $$totalSinPropina")
    println("Propina (10%):      $$propina")
    println("Total final:        $$totalConPropina")

    // 6. Prueba cambiando aceptación de propina a false
    cuentaMesa1.aceptaPropina = false
    println("\n--- Resumen de Cuenta (Acepta Propina: ${cuentaMesa1.aceptaPropina}) ---")
    println("Total sin propina: $${cuentaMesa1.calcularTotalSinPropina()}")
    println("Propina (10%):      $${cuentaMesa1.calcularPropina()}")
    println("Total final:        $${cuentaMesa1.calcularTotalConPropina()}")
}
