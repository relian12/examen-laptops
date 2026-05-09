package com.example.examenlaptops

import java.util.Date

enum class TipoLaptop {

    GAMER,
    OFICINA,
    ULTRABOOK
}

enum class MarcaLaptop(
    val precioLaptop: Double

) {
    DELL(8500.0),
    HP(7200.0),
    LENOVO(6800.0),
    ASUS(9100.0),
    ACER(6400.0),

}

data class LaptopRecord(
    val cliente: String,
    val marca: MarcaLaptop,
    val tipo: TipoLaptop,
    val cantidad: Int,
    val totalPagar: Double,
    val fecha: Date = Date()
)
