package com.example.restaurant1app

import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.widget.EditText
import android.widget.Switch
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.example.restaurant1app.modelo1.CuentaMesa
import com.example.restaurant1app.modelo1.ItemMenu
import java.text.NumberFormat
import java.util.Locale

class MainActivity : AppCompatActivity() {

    // 1. Declarar las vistas
    private lateinit var etPastel: EditText
    private lateinit var etCazuela: EditText
    private lateinit var switchPropina: Switch
    private lateinit var tvComidaTotal: TextView
    private lateinit var tvPropinaTotal: TextView
    private lateinit var tvTotalFinal: TextView

    // 2. Crear los objetos de tus clases
    private val cuenta = CuentaMesa()
    private val pastel = ItemMenu("Pastel de Choclo", 45.0)
    private val cazuela = ItemMenu("Cazuela", 10.0)

    // 3. Formateador de moneda (Punto 5 del taller: dinero estadounidense)
    private val formatoMoneda = NumberFormat.getCurrencyInstance(Locale.US)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // 4. Enlazar las vistas con tu XML (Revisa que los IDs coincidan)
        etPastel = findViewById(R.id.editTextText4)
        etCazuela = findViewById(R.id.editTextText5)
        switchPropina = findViewById(R.id.switch1)

        // Cambia estos IDs si en tu XML se llaman diferente (ej. textView14)
        tvComidaTotal = findViewById(R.id.textView16)
        tvPropinaTotal = findViewById(R.id.textView17)
        tvTotalFinal = findViewById(R.id.textView18)

        // 5. Configurar los eventos
        configurarEventos()

        // 6. Hacer un cálculo inicial por si el usuario no toca nada
        actualizarTotales()
    }

    private fun configurarEventos() {
        // Evento TextChanged para el Pastel
        etPastel.addTextChangedListener(object : TextWatcher {
            override fun afterTextChanged(s: Editable?) {
                val cantidad = s.toString().toIntOrNull() ?: 0
                cuenta.agregarItem(pastel, cantidad)
                actualizarTotales()
            }
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
        })

        // Evento TextChanged para la Cazuela
        etCazuela.addTextChangedListener(object : TextWatcher {
            override fun afterTextChanged(s: Editable?) {
                val cantidad = s.toString().toIntOrNull() ?: 0
                cuenta.agregarItem(cazuela, cantidad)
                actualizarTotales()
            }
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
        })

        // Evento CheckedChange para el Switch de la Propina
        switchPropina.setOnCheckedChangeListener { _, isChecked ->
            cuenta.aceptaPropina = isChecked
            actualizarTotales()
        }
    }

    // Función que actualiza los TextView en pantalla
    private fun actualizarTotales() {
        val totalComida = cuenta.calcularTotalSinPropina()
        val propina = cuenta.calcularPropina()
        val totalFinal = cuenta.calcularTotalConPropina()

        // Usamos el formateador para que se vea como $55.00
        tvComidaTotal.text = formatoMoneda.format(totalComida)
        tvPropinaTotal.text = formatoMoneda.format(propina)
        tvTotalFinal.text = formatoMoneda.format(totalFinal)
    }
}