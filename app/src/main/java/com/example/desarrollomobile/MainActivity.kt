package com.example.desarrollomobile

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import java.time.LocalDate

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            VerificadorBisiestoApp()
        }
    }
}

@Composable
fun VerificadorBisiestoApp() {
    var resultado by remember { mutableStateOf("") }
    var mostrar by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(32.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(modifier = Modifier.height(32.dp))

        Button(onClick = {
            val hoy = LocalDate.now()
            val anio = hoy.year
            val esBisiesto =  when {
                anio % 400 == 0 -> true
                anio % 100 == 0 -> false
                anio % 4 == 0   -> true
                else            -> false
            }

            resultado = """
                ${if (esBisiesto) "SÍ es un año bisiesto" else "NO es un año bisiesto."}
                Fecha actual: $hoy
            """.trimIndent()

            mostrar = true
        }) {
            Text(text = "Verificador Bisiesto", fontSize = 19.sp)
        }

        Spacer(modifier = Modifier.height(27.dp))

        if (mostrar) {
                Text(
                    text = resultado,
                    modifier = Modifier.padding(19.dp),
                    fontSize = 16.sp,
                    lineHeight = 28.sp
                )
        }
    }
}
