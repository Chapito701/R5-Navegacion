
package udeg.cuvalles.r5_navegacion

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import udeg.cuvalles.r5_navegacion.navigation.AppNavigation
import udeg.cuvalles.r5_navegacion.ui.theme.R5_NavegacionTheme

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()

        setContent {
            R5_NavegacionTheme {
                AppNavigation()
            }
        }
    }
}
