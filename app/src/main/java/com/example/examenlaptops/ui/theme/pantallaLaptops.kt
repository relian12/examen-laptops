package com.example.examenlaptops.ui.theme

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.examenlaptops.MarcaLaptop
import com.example.examenlaptops.TipoLaptop
import com.example.examenlaptops.ViewModelLaptop
import java.text.SimpleDateFormat
import java.util.Locale

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PantallaLaptops(

    viewModel: ViewModelLaptop,

    modifier: Modifier = Modifier
) {

    var textoCliente by remember {
        mutableStateOf("")
    }

    var textoCantidad by remember {
        mutableStateOf("")
    }
    var tipoSeleccionado by remember {
        mutableStateOf(TipoLaptop.GAMER)
    }
    var marcaSeleccionada by remember {
        mutableStateOf(MarcaLaptop.HP)
    }
    var menuTipoExpandido by remember {
        mutableStateOf(false)
    }
    var menuMarcaExpandido by remember {
        mutableStateOf(false)
    }
    val formatoFecha = SimpleDateFormat(
        "dd/MM/yyyy HH:mm",
        Locale.getDefault()
    )

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(10.dp)
    ) {

        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(20.dp),
            elevation = CardDefaults.cardElevation(
                defaultElevation = 6.dp
            )
        ) {

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(12.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Text(
                    text = "Registro de Laptops",
                    fontWeight = FontWeight.Bold,
                    fontSize = 18.sp,
                    color = MaterialTheme.colorScheme.primary
                )
                OutlinedTextField(
                    value = textoCliente,
                    onValueChange = {
                        textoCliente = it
                    },

                    label = {
                        Text("Cliente")
                    },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true
                )

                ExposedDropdownMenuBox(
                    expanded = menuMarcaExpandido,
                    onExpandedChange = {
                        menuMarcaExpandido = !menuMarcaExpandido
                    }
                ) {

                    OutlinedTextField(
                        value = marcaSeleccionada.name,
                        onValueChange = {},
                        readOnly = true,
                        label = {
                            Text("Marca")
                        },

                        trailingIcon = {
                            ExposedDropdownMenuDefaults.TrailingIcon(
                                expanded = menuMarcaExpandido
                            )
                        },

                        modifier = Modifier
                            .menuAnchor()
                            .fillMaxWidth()
                    )

                    ExposedDropdownMenu(
                        expanded = menuMarcaExpandido,
                        onDismissRequest = {
                            menuMarcaExpandido = false
                        }
                    ) {

                        MarcaLaptop.values().forEach { marca ->
                            DropdownMenuItem(
                                text = {
                                    Text(
                                        "${marca.name} - Q${marca.precioLaptop}"
                                    )
                                },
                                onClick = {
                                    marcaSeleccionada = marca
                                    menuMarcaExpandido = false
                                }
                            )
                        }
                    }
                }

                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.primaryContainer
                    )
                ) {

                    Column(
                        modifier = Modifier.padding(8.dp)
                    ) {

                        Text(
                            text = "Precio",
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = "Q${marcaSeleccionada.precioLaptop}",
                            fontSize = 20.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) { OutlinedTextField(
                        value = textoCantidad,
                        onValueChange = {
                            textoCantidad = it
                        },

                        label = { Text("Cantidad")
                        },

                        keyboardOptions = KeyboardOptions(
                            keyboardType = KeyboardType.Number
                        ),

                        modifier = Modifier.weight(1f),
                        singleLine = true
                    )

                    ExposedDropdownMenuBox(
                        expanded = menuTipoExpandido,
                        onExpandedChange = {
                            menuTipoExpandido = !menuTipoExpandido
                        },

                        modifier = Modifier.weight(1f)
                    ) { OutlinedTextField(
                            value = tipoSeleccionado.name,
                            onValueChange = {},
                            readOnly = true,
                            label = {
                                Text("Tipo")
                            },

                            trailingIcon = {
                                ExposedDropdownMenuDefaults.TrailingIcon(
                                    expanded = menuTipoExpandido
                                )
                            },

                            modifier = Modifier
                                .menuAnchor()
                                .fillMaxWidth()
                        )

                        ExposedDropdownMenu(
                            expanded = menuTipoExpandido,
                            onDismissRequest = {
                                menuTipoExpandido = false
                            }
                        ) {

                            TipoLaptop.values().forEach { tipo ->
                                DropdownMenuItem(
                                    text = {
                                        Text(tipo.name)
                                    },

                                    onClick = {
                                        tipoSeleccionado = tipo
                                        menuTipoExpandido = false
                                    }
                                )
                            }
                        }
                    }
                }

                val cantidad =
                    textoCantidad.toIntOrNull() ?: 0

                val subtotal =
                    cantidad * marcaSeleccionada.precioLaptop

                val incremento = when (tipoSeleccionado) {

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

                val total =
                    subtotal + incremento

                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.secondaryContainer
                    )
                ) {

                    Column(
                        modifier = Modifier.padding(8.dp)
                    ) {

                        Text(
                            text = "Total",
                            fontWeight = FontWeight.Bold
                        )

                        Text(
                            text = "Q$total",
                            fontSize = 22.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }

                Button(

                    onClick = {
                        if (
                            textoCliente.isNotBlank() &&
                            cantidad > 0
                        ) { viewModel.agregarLaptop(
                                textoCliente,
                                marcaSeleccionada,
                                tipoSeleccionado,
                                cantidad
                            )
                            textoCliente = ""
                            textoCantidad = ""
                        }
                    },

                    modifier = Modifier
                        .fillMaxWidth()
                        .height(44.dp)
                ) {

                    Text(
                        text = "Guardar Laptop"
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = "Historial",
            fontWeight = FontWeight.Bold,
            fontSize = 16.sp
        )

        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.spacedBy(10.dp),
            contentPadding = PaddingValues(bottom = 20.dp)
        ) {

            items(viewModel.registros.reversed()) { laptop ->
                ElevatedCard(
                    modifier = Modifier.fillMaxWidth()
                ) { Column(
                        modifier = Modifier.padding(14.dp)
                    ) {

                        Row( modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {

                            Column {
                                Text(
                                    text = laptop.cliente,
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 16.sp
                                )

                                Text(
                                    text = laptop.marca.name
                                )
                            }

                            AssistChip(
                                onClick = {},
                                label = {
                                    Text(laptop.tipo.name)
                                }
                            )
                        }

                        Spacer(modifier = Modifier.height(8.dp))
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {

                            Text(
                                text = "Cantidad: ${laptop.cantidad}"
                            )

                            Text(
                                text = "Q${laptop.totalPagar}",
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.primary
                            )
                        }

                        Spacer(modifier = Modifier.height(4.dp))

                        Text(
                            text = formatoFecha.format(laptop.fecha),
                            fontSize = 11.sp
                        )
                    }
                }
            }
        }
    }
}
