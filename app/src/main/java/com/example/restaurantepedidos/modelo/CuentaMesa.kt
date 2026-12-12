package com.example.restaurantepedidos.modelo

// Administra la lista de platos pedidos y calcula totales y propina
class CuentaMesa(val mesa: Int) {
    private val _items: MutableList<ItemMesa> = mutableListOf()
    var aceptaPropina: Boolean = true

    // Agrega un plato creando el objeto ItemMesa internamente
    fun agregarItem(itemMenu: ItemMenu, cantidad: Int) {
        _items.add(ItemMesa(itemMenu, cantidad))
    }

    // Agrega un objeto ItemMesa existente a la lista
    fun agregarItem(itemMesa: ItemMesa) {
        _items.add(itemMesa)
    }

    // Calcula la suma de los subtotales de todos los platos sin propina
    fun calcularTotalSinPropina(): Int {
        var total = 0
        for (item in _items) {
            total += item.calcularSubtotal()
        }
        return total
    }

    // Calcula el 10% de propina si el interruptor está activado
    fun calcularPropina(): Int {
        return if (aceptaPropina) {
            (calcularTotalSinPropina() * 0.10).toInt()
        } else {
            0
        }
    }

    // Suma el total de la comida más la propina
    fun calcularTotalConPropina(): Int {
        return calcularTotalSinPropina() + calcularPropina()
    }
}