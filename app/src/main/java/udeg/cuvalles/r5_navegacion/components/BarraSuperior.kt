
package udeg.cuvalles.r5_navegacion.components

import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.runtime.Composable
import androidx.compose.material3.ExperimentalMaterial3Api

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BarraSuperior(
    titulo: String,
    mostrarRegreso: Boolean = false,
    alRegresar: () -> Unit = {}
) {
    TopAppBar(
        title = {
            Text(text = titulo)
        },
        navigationIcon = {
            if (mostrarRegreso) {
                IconButton(onClick = alRegresar) {
                    Icon(
                        imageVector = Icons.Default.ArrowBack,
                        contentDescription = "Regresar"
                    )
                }
            }
        }
    )
}
