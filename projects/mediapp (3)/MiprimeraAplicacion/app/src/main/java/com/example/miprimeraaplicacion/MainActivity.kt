package com.example.miprimeraaplicacion

import android.R
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.miprimeraaplicacion.ui.theme.MiprimeraAplicacionTheme
import android.util.Log

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        if (savedInstanceState == null){
            val homeFragment = HomeFragment() // 1. instanciamos el fragment
            supportFragmentManager.beginTransaction() //2. iniciamos la transaccion
        }

        enableEdgeToEdge()
        setContent {
            MiprimeraAplicacionTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Greeting(
                        name = "Daniel",
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
    override fun onStart() {
        super.onStart()
        Log.d("LIFECYCLE", "La actividad es visible")
    }

    override fun onResume() {
        super.onResume()
        Log.d("LIFECYCLE", "Interactiva y en primer plano")
    }

    override fun onPause() {
        super.onPause()
        // Detengan procesos que consuman batería aquí
        Log.d("LIFECYCLE", "Perdiendo el foco [onPause]")
    }
    override  fun onStop(){
        super.onStop()
        Log.d("LIFECYCLE", "La actividad ya no es visible")

    }
    override fun onDestroy(){
        super.onDestroy()
        Log.d("LIFECYCLE", "La actividad ha sido destruida")
    }

}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    MiprimeraAplicacionTheme {
        Greeting("Daniel")
    }
}