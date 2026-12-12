package com.example.restaurantepedidos

import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.widget.EditText
import android.widget.Switch
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.example.restaurantepedidos.modelo.CuentaMesa
import com.example.restaurantepedidos.modelo.ItemMenu
import com.example.restaurantepedidos.modelo.ItemMesa
import java.text.NumberFormat
import java.util.Locale

class MainActivity : AppCompatActivity() {

    // Formateador de moneda para pesos chilenos (ej. $12.000)
    private val formatoPesos: NumberFormat = NumberFormat.getCurrencyInstance(Locale("es", "CL"))

    // Instancias de los platos del menú y de la mesa
    private val pastelChoclo = ItemMenu("Pastel de Choclo", "12000")
    private val cazuela = ItemMenu("Cazuela", "10000")
    private val itemPastel = ItemMesa(pastelChoclo, 0)
    private val itemCazuela = ItemMesa(cazuela, 0)
    private val cuentaMesa = CuentaMesa(1)

    // Variables para las vistas de la interfaz
    private lateinit var etCantPastel: EditText
    private lateinit var etCantCazuela: EditText
    private lateinit var tvSubtotalPastel: TextView
    private lateinit var tvSubtotalCazuela: TextView
    private lateinit var tvTotalComida: TextView
    private lateinit var swPropina: Switch
    private lateinit var tvMontoPropina: TextView
    private lateinit var tvTotalFinal: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Registrar los ítems en la cuenta de la mesa
        cuentaMesa.agregarItem(itemPastel)
        cuentaMesa.agregarItem(itemCazuela)

        // Enlazar componentes visuales por su ID
        etCantPastel = findViewById(R.id.etCantPastel)
        etCantCazuela = findViewById(R.id.etCantCazuela)
        tvSubtotalPastel = findViewById(R.id.tvSubtotalPastel)
        tvSubtotalCazuela = findViewById(R.id.tvSubtotalCazuela)
        tvTotalComida = findViewById(R.id.tvTotalComida)
        swPropina = findViewById(R.id.swPropina)
        tvMontoPropina = findViewById(R.id.tvMontoPropina)
        tvTotalFinal = findViewById(R.id.tvTotalFinal)

        // Inicializar valores en pantalla
        swPropina.isChecked = true
        cuentaMesa.aceptaPropina = true
        actualizarMontos()

        // Escuchar cambios de texto en la cantidad de Pastel de Choclo
        etCantPastel.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
            override fun afterTextChanged(s: Editable?) {
                itemPastel.cantidad = s.toString().toIntOrNull() ?: 0
                actualizarMontos()
            }
        })

        // Escuchar cambios de texto en la cantidad de Cazuela
        etCantCazuela.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
            override fun afterTextChanged(s: Editable?) {
                itemCazuela.cantidad = s.toString().toIntOrNull() ?: 0
                actualizarMontos()
            }
        })

        // Escuchar cambios en el interruptor de propina
        swPropina.setOnCheckedChangeListener { _, isChecked ->
            cuentaMesa.aceptaPropina = isChecked
            actualizarMontos()
        }
    }

    // Calcula y actualiza en pantalla todos los subtotales y totales formateados
    private fun actualizarMontos() {
        tvSubtotalPastel.text = formatoPesos.format(itemPastel.calcularSubtotal())
        tvSubtotalCazuela.text = formatoPesos.format(itemCazuela.calcularSubtotal())
        tvTotalComida.text = formatoPesos.format(cuentaMesa.calcularTotalSinPropina())
        tvMontoPropina.text = formatoPesos.format(cuentaMesa.calcularPropina())
        tvTotalFinal.text = formatoPesos.format(cuentaMesa.calcularTotalConPropina())
    }
}