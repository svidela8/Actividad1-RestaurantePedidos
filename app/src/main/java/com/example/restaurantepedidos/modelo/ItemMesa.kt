package com.example.restaurantepedidos.modelo

// Asocia un platillo del menú con la cantidad solicitada en la mesa
class ItemMesa(
    val itemMenu: ItemMenu,
    var cantidad: Int
) {
    // Calcula el subtotal multiplicando el precio unitario por la cantidad
    fun calcularSubtotal(): Int {
        val precioUnitario = itemMenu.precio.toIntOrNull() ?: 0
        return precioUnitario * cantidad
    }
}