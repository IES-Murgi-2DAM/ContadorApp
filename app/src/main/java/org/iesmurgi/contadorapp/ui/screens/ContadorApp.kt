package org.iesmurgi.contadorapp.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.setValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import org.iesmurgi.contadorapp.ui.components.Contador
import org.iesmurgi.contadorapp.ui.icons.add
import org.iesmurgi.contadorapp.ui.icons.refresh
import org.iesmurgi.contadorapp.ui.theme.ContadorAppTheme
import org.iesmurgi.contadorapp.ui.theme.Pink80

@Composable
fun ContadorApp(modifier: Modifier = Modifier) {
    var contador1 by remember { mutableIntStateOf(0) }
    var contador2 by remember { mutableIntStateOf(0) }

    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.SpaceEvenly,
        modifier = modifier
    ) {
        Text(
            text = "Contador general: ${contador1 + contador2}",
            fontSize = MaterialTheme.typography.headlineLarge.fontSize
        )
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center,
            modifier = Modifier.fillMaxWidth()
        ) {
            Contador(
                nombre = "Contador 1",
                contador = contador1.toString(),
                onIncrementar = { contador1++ },
                onReset = { contador1 = 0 },
                modifier = Modifier.weight(1f)
            )
            Contador(
                nombre = "Contador 2",
                contador = contador2.toString(),
                onIncrementar = { contador2++ },
                onReset = { contador2 = 0 },
                modifier = Modifier.weight(1f)
            )
        }
    }


}

@Preview(showBackground = true)
@Composable
fun ContadorAppPreview() {
    ContadorAppTheme {
        ContadorApp()
    }
}
