package gbcorp.c002.vertexhalo.pro

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.ui.graphics.toArgb
import gbcorp.c002.vertexhalo.pro.ui.composable.approot.AppRoot
import gbcorp.c002.vertexhalo.pro.ui.theme.VRTXHPrimary
import gbcorp.c002.vertexhalo.pro.ui.theme.ProductAppDNHMETheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge(statusBarStyle = SystemBarStyle.dark(VRTXHPrimary.toArgb()))
        setContent {
            ProductAppDNHMETheme {
                AppRoot()
            }
        }
    }
}