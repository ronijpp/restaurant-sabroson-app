package com.example.restaurant1app.modelo1

class CuentaMesa {
    val items: MutableList<ItemMesa> = mutableListOf()
    var aceptaPropina: Boolean = true

    fun agregarItem(itemMenu: ItemMenu, cantidad: Int) {
        val itemExistente = items.find { it.itemMenu.nombre == itemMenu.nombre }

        if (itemExistente != null) {
            itemExistente.cantidad = cantidad
        } else {
            items.add(ItemMesa(itemMenu, cantidad))
        }
    }

    fun calcularTotalSinPropina(): Double {
        var total = 0.0
        for (item in items) {
            total += item.calcularSubtotal()
        }
        return total
    }

    fun calcularPropina(): Double {
        if (!aceptaPropina) return 0.0
        return calcularTotalSinPropina() * 0.10 // 10% de propina
    }

    fun calcularTotalConPropina(): Double {
        return calcularTotalSinPropina() + calcularPropina()
    }
}