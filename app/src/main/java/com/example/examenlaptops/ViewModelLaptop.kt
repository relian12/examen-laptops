package com.example.examenlaptops

import androidx.compose.runtime.mutableStateListOf
import androidx.lifecycle.ViewModel

class ViewModelLaptop : ViewModel() {

    private val _registros = mutableStateListOf<LaptopRecord>()
    val registros: List<LaptopRecord>
        get() = _registros

    fun agregarLaptop(
        cliente: String,
        marca: MarcaLaptop,
        tipo: TipoLaptop,
        cantidad: Int
    ) {

        val subtotal =
            cantidad * marca.precioLaptop
        val incremento = when (tipo) {
            TipoLaptop.GAMER -> {
                subtotal * 0.15
            }
            TipoLaptop.OFICINA -> {
                subtotal * 0.05
            }
            TipoLaptop.ULTRABOOK -> {
                subtotal * 0.10
            }
        }

        val totalFinal =
            subtotal + incremento

        val laptop = LaptopRecord(
            cliente = cliente,
            marca = marca,
            tipo = tipo,
            cantidad = cantidad,
            totalPagar = totalFinal
        )

        _registros.add(laptop)
    }
}
