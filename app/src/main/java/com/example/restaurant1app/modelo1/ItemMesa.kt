package com.example.restaurant1app.modelo1

class ItemMesa(var itemMenu: ItemMenu, var cantidad: Int) {

    fun calcularSubtotal(): Double {
        return itemMenu.precio * cantidad
    }
}