package com.restaurante

import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.widget.EditText
import android.widget.Switch
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.restaurante.modelo.CuentaMesa
import com.restaurante.modelo.ItemMesa
import com.restaurante.modelo.ItemMenu
import java.text.NumberFormat
import java.util.Locale

/**
 * Controladora principal de la interfaz de usuario de la aplicación.
 *
 * Se encarga de vincular las vistas definidas en el layout XML con el modelo de negocio ([CuentaMesa]),
 * gestionando la reactividad mediante listeners en tiempo real y formateando las salidas de moneda.
 */
class MainActivity : AppCompatActivity() {

    // =========================================================================
    // MODELO DE NEGOCIO (ESTADO DE LA APLICACIÓN)
    // =========================================================================

    // Definición de los platillos del menú del restaurante
    private val productoPastelChoclo = ItemMenu(nombre = "Pastel de Choclo", precio = 12000)
    private val productoCazuela = ItemMenu(nombre = "Cazuela de Vacuno", precio = 10000)

    // Creación de los consumos individuales asociados a la mesa (inicializados en 0)
    private val consumoPastelChoclo = ItemMesa(itemMenu = productoPastelChoclo, cantidad = 0)
    private val consumoCazuela = ItemMesa(itemMenu = productoCazuela, cantidad = 0)

    // Instancia principal de la cuenta de la mesa que agrupa todos los consumos
    private val cuentaMesa = CuentaMesa(
        items = mutableListOf(consumoPastelChoclo, consumoCazuela),
        aceptaPropina = true
    )

    // =========================================================================
    // VISTAS DE LA INTERFAZ DE USUARIO (UI)
    // =========================================================================

    private lateinit var campoCantidadPastel: EditText
    private lateinit var campoCantidadCazuela: EditText
    private lateinit var switchPropina: Switch
    private lateinit var textoTotalComida: TextView
    private lateinit var textoMontoPropina: TextView
    private lateinit var textoTotalFinal: TextView

    // Formateador estándar de moneda configurado para Pesos Chilenos (CLP)
    private val formateadorMoneda: NumberFormat = NumberFormat.getCurrencyInstance(Locale("es", "CL"))

    // =========================================================================
    // CICLO DE VIDA DE LA ACTIVIDAD
    // =========================================================================

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Paso 1: Enlazar componentes del XML con las propiedades Kotlin
        inicializarVistas()

        // Paso 2: Configurar los escuchadores de eventos reactivos
        configurarListenersReactivos()

        // Paso 3: Realizar la renderización inicial de los datos en pantalla
        actualizarTotalesEnPantalla()
    }

    // =========================================================================
    // MÉTODOS AUXILIARES DE LA INTERFAZ
    // =========================================================================

    /**
     * Vincula las variables de clase con los elementos visuales del archivo layout XML utilizando findViewById.
     */
    private fun inicializarVistas() {
        campoCantidadPastel = findViewById(R.id.etCantidadPastel)
        campoCantidadCazuela = findViewById(R.id.etCantidadCazuela)
        switchPropina = findViewById(R.id.swPropina)
        textoTotalComida = findViewById(R.id.tvTotalComida)
        textoMontoPropina = findViewById(R.id.tvMontoPropina)
        textoTotalFinal = findViewById(R.id.tvTotalFinal)

        // Sincroniza el estado inicial del Switch con la propiedad del modelo
        switchPropina.isChecked = cuentaMesa.aceptaPropina
    }

    /**
     * Configura la gestión de eventos reactivos para detectar cambios del usuario en tiempo real.
     */
    private fun configurarListenersReactivos() {

        // Listener reactivo para el cambio de texto en la cantidad de Pastel de Choclo
        campoCantidadPastel.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
            override fun afterTextChanged(editable: Editable?) {
                // Convierte la entrada a entero de forma segura; si está vacío o no es válido, asigna 0
                val nuevaCantidad = editable.toString().toIntOrNull() ?: 0
                consumoPastelChoclo.cantidad = nuevaCantidad
                actualizarTotalesEnPantalla()
            }
        })

        // Listener reactivo para el cambio de texto en la cantidad de Cazuela
        campoCantidadCazuela.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
            override fun afterTextChanged(editable: Editable?) {
                // Convierte la entrada a entero de forma segura; si está vacío o no es válido, asigna 0
                val nuevaCantidad = editable.toString().toIntOrNull() ?: 0
                consumoCazuela.cantidad = nuevaCantidad
                actualizarTotalesEnPantalla()
            }
        })

        // Listener reactivo para la conmutación del Switch de propina
        switchPropina.setOnCheckedChangeListener { _, estaChequeado ->
            // Actualiza la propiedad del modelo según la selección del usuario
            cuentaMesa.aceptaPropina = estaChequeado
            actualizarTotalesEnPantalla()
        }
    }

    /**
     * Consulta los montos calculados al modelo [CuentaMesa], les aplica el formato
     * de moneda de Chile ($ CLP) y actualiza las vistas en pantalla.
     */
    private fun actualizarTotalesEnPantalla() {
        // Cálculo de montos desde la lógica del negocio
        val subtotalComida = cuentaMesa.calcularTotalSinPropina()
        val montoPropina = cuentaMesa.calcularPropina()
        val totalDefinitivo = cuentaMesa.calcularTotalConPropina()

        // Formateo y actualización de la vista UI
        textoTotalComida.text = formateadorMoneda.format(subtotalComida)
        textoMontoPropina.text = formateadorMoneda.format(montoPropina)
        textoTotalFinal.text = formateadorMoneda.format(totalDefinitivo)
    }
}
