
package udeg.cuvalles.r5_navegacion.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import udeg.cuvalles.r5_navegacion.model.Producto

@Composable
fun RegistroProducto(
    onRegistrar: (Producto) -> Unit
) {
    var id by remember { mutableStateOf("") }
    var nombre by remember { mutableStateOf("") }
    var precio by remember { mutableStateOf("") }

    var mensajeError by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {

        Text(
            text = "ID",
            style = MaterialTheme.typography.titleMedium
        )

        OutlinedTextField(
            value = id,
            onValueChange = { id = it },
            modifier = Modifier.fillMaxWidth(),
            placeholder = { Text("Ingrese el ID") },
            singleLine = true
        )

        Text(
            text = "Nombre",
            style = MaterialTheme.typography.titleMedium
        )

        OutlinedTextField(
            value = nombre,
            onValueChange = { nombre = it },
            modifier = Modifier.fillMaxWidth(),
            placeholder = { Text("Ingrese el nombre") },
            singleLine = true
        )

        Text(
            text = "Precio",
            style = MaterialTheme.typography.titleMedium
        )

        OutlinedTextField(
            value = precio,
            onValueChange = { precio = it },
            modifier = Modifier.fillMaxWidth(),
            placeholder = { Text("Ingrese el precio") },
            singleLine = true
        )

        if (mensajeError.isNotEmpty()) {
            Text(
                text = mensajeError,
                color = MaterialTheme.colorScheme.error
            )
        }

        Spacer(modifier = Modifier.weight(1f))

        Button(
            onClick = {
                val precioConvertido = precio.toDoubleOrNull()

                if (id.isBlank() || nombre.isBlank() || precio.isBlank()) {
                    mensajeError = "Todos los campos son obligatorios"
                } else if (precioConvertido == null || precioConvertido < 0) {
                    mensajeError = "Ingrese un precio válido"
                } else {
                    val producto = Producto(
                        id = id.trim(),
                        nombre = nombre.trim(),
                        precio = precioConvertido
                    )

                    onRegistrar(producto)
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Registrar")
        }
    }
}
