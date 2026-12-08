
package udeg.cuvalles.r5_navegacion.navigation

import android.net.Uri
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.navArgument

import udeg.cuvalles.r5_navegacion.components.BarraSuperior
import udeg.cuvalles.r5_navegacion.model.Producto
import udeg.cuvalles.r5_navegacion.screens.ListaProductos
import udeg.cuvalles.r5_navegacion.screens.RegistroProducto

@Composable
fun AppNavigation() {

    val navController = rememberNavController()

    val productos = remember {
        mutableStateListOf<Producto>()
    }

    val navBackStackEntry by
    navController.currentBackStackEntryAsState()

    val rutaActual = navBackStackEntry?.destination?.route

    Scaffold(
        topBar = {
            BarraSuperior(
                titulo = if (rutaActual == "registro") {
                    "Registro de producto"
                } else {
                    "My App Reg"
                },
                mostrarRegreso = rutaActual == "registro",
                alRegresar = {
                    navController.popBackStack()
                }
            )
        }
    ) { paddingValues ->

        NavHost(
            navController = navController,
            startDestination = "lista",
            modifier = Modifier.padding(paddingValues)
        ) {

            composable(
                route = "lista?productoId={productoId}&productoNombre={productoNombre}&productoPrecio={productoPrecio}",
                arguments = listOf(

                    navArgument("productoId") {
                        type = NavType.StringType
                        nullable = true
                        defaultValue = null
                    },

                    navArgument("productoNombre") {
                        type = NavType.StringType
                        nullable = true
                        defaultValue = null
                    },

                    navArgument("productoPrecio") {
                        type = NavType.StringType
                        nullable = true
                        defaultValue = null
                    }
                )
            ) { backStackEntry ->

                val id = backStackEntry.arguments
                    ?.getString("productoId")

                val nombre = backStackEntry.arguments
                    ?.getString("productoNombre")

                val precio = backStackEntry.arguments
                    ?.getString("productoPrecio")

                LaunchedEffect(id, nombre, precio) {

                    if (id != null && nombre != null && precio != null) {

                        val nuevoProducto = Producto(
                            id = id,
                            nombre = nombre,
                            precio = precio.toDoubleOrNull() ?: 0.0
                        )

                        if (productos.none {
                                it.id == nuevoProducto.id
                            }) {
                            productos.add(nuevoProducto)
                        }
                    }
                }

                ListaProductos(
                    productos = productos,
                    onAgregar = {
                        navController.navigate("registro")
                    }
                )
            }

            composable(
                route = "registro"
            ) {

                RegistroProducto(
                    onRegistrar = { producto ->

                        val id = Uri.encode(producto.id)
                        val nombre = Uri.encode(producto.nombre)
                        val precio = producto.precio.toString()

                        navController.navigate(
                            "lista?productoId=$id&productoNombre=$nombre&productoPrecio=$precio"
                        ) {
                            popUpTo("lista") {
                                inclusive = true
                            }
                        }
                    }
                )
            }
        }
    }
}
