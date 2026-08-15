# 🍽️ App de Restaurante Chileno - Evaluación 1 (Programación II)

**Estudiante:** Juan Alfredo Zúñiga Codoceo  
**Asignatura:** Programación II  
**Tecnologías:** Kotlin | Android SDK | ConstraintLayout | MVC | Git  

---

## 📌 Descripción del Proyecto

Aplicación móvil desarrollada en **Kotlin** para Android que gestiona la toma de pedidos y cálculo automático de cuentas para un restaurante típico chileno. La app permite seleccionar cantidades de platillos (*Pastel de Choclo* a $12.000 y *Cazuela de Vacuno* a $10.000), alternar la inclusión de propina sugerida (10%) y visualizar en tiempo real los subtotales, propina y total final formateados en **Pesos Chilenos ($ CLP)**.

---

## 🚀 Características Principales

* **Lógica de Negocio POO (`com.restaurante.modelo`):**
  * `ItemMenu`: Representa los productos con su nombre y precio inmutable (`data class`).
  * `ItemMesa`: Relaciona un `ItemMenu` con la cantidad pedida y calcula el subtotal.
  * `CuentaMesa`: Lista mutable de consumos, control de propina (10%) y cálculos globales.
* **Diseño Reactivo en XML (`ConstraintLayout`):**
  * Layout declarativo plano, sin anidamientos.
  * Entradas numéricas seguras (`inputType="number"`).
  * Control conmutador (`Switch`) para activar/desactivar propina.
* **Reactividad en Tiempo Real (`MainActivity.kt`):**
  * Listeners reactivos `addTextChangedListener` y `setOnCheckedChangeListener`.
  * Formateo de moneda local usando `NumberFormat.getCurrencyInstance(Locale("es", "CL"))`.
  * Validación nulo-segura (`toIntOrNull() ?: 0`) para evitar cierres imprevistos.

---

## 📁 Estructura del Proyecto

```text
Programacion 2/
├── com/restaurante/modelo/
│   ├── ItemMenu.kt          # Clase data del producto
│   ├── ItemMesa.kt          # Relación producto y cantidad
│   └── CuentaMesa.kt        # Gestión de consumos y totales
├── res/layout/
│   └── activity_main.xml    # Interfaz gráfica en ConstraintLayout
├── MainActivity.kt          # Controlador principal (MVC)
├── Informe_Tecnico_Programacion2_Juan_Zuniga.pdf  # Informe técnico en PDF
└── README.md                # Documentación del repositorio
```

---

## 💻 Instrucciones de Ejecución

1. Clonar el repositorio:
   ```bash
   git clone https://github.com/Juan-Zuniga-Codoceo/programacion2-evaluacion1.git
   ```
2. Abrir **Android Studio** (versión Hedgehog / Iguana / Jellyfish o superior).
3. Seleccionar **Open an Existing Project** y navegar hasta la carpeta clonada.
4. Sincronizar Gradle (`Sync Project with Gradle Files`).
5. Ejecutar en un emulador Android (API Level 24+) o dispositivo físico conectado mediante depuración USB.

---

## 📄 Documentación Adjunta

El proyecto incluye el informe técnico completo en formato PDF:
* `Informe_Tecnico_Programacion2_Juan_Zuniga.pdf`: Detalle técnico de la arquitectura, diagramas, gestión de eventos y resolución de errores.
# programacion2-evaluacion1
