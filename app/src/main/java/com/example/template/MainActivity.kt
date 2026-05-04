package com.example.template

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AcUnit
import androidx.compose.material.icons.filled.WbSunny
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.template.ui.theme.TermostatoTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            TermostatoTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    ThermostatScreen(
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun ThermostatScreen(modifier: Modifier = Modifier) {
    var temperature by remember { mutableIntStateOf(20) }

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(horizontal = 24.dp, vertical = 32.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        TemperatureDisplay(temperature = temperature)
        Spacer(modifier = Modifier.height(40.dp))
        TemperatureControls(
            onDecrease = { temperature -= 1 },
            onIncrease = { temperature += 1 }
        )
    }
}

/** Componente sin estado interno: solo muestra datos recibidos del padre. */
@Composable
fun TemperatureDisplay(
    temperature: Int,
    modifier: Modifier = Modifier
) {
    val isHotOrEqual = temperature >= 25
    val accentColor = if (isHotOrEqual) Color.Red else Color.Blue

    Column(
        modifier = modifier.padding(vertical = 8.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Icon(
            imageVector = if (isHotOrEqual) Icons.Default.WbSunny else Icons.Default.AcUnit,
            contentDescription = null,
            tint = accentColor,
            modifier = Modifier.size(72.dp)
        )
        Spacer(modifier = Modifier.height(16.dp))
        Text(
            text = "$temperature °C",
            color = accentColor,
            fontSize = 42.sp,
            fontWeight = FontWeight.SemiBold
        )
    }
}

/** Solo botones que delegan las acciones en lambdas definidas por el padre (state hoisting). */
@Composable
fun TemperatureControls(
    onDecrease: () -> Unit,
    onIncrease: () -> Unit,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier.padding(horizontal = 8.dp),
        horizontalArrangement = Arrangement.spacedBy(16.dp, Alignment.CenterHorizontally),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Button(
            onClick = onDecrease,
            modifier = Modifier.padding(horizontal = 4.dp)
        ) {
            Text("Bajar")
        }
        Spacer(modifier = Modifier.width(8.dp))
        Button(
            onClick = onIncrease,
            modifier = Modifier.padding(horizontal = 4.dp)
        ) {
            Text("Subir")
        }
    }
}

@Preview(showBackground = true)
@Composable
fun ThermostatPreview() {
    TermostatoTheme {
        ThermostatScreen()
    }
}
