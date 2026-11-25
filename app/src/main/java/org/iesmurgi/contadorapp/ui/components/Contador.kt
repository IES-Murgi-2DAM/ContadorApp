package org.iesmurgi.contadorapp.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import org.iesmurgi.contadorapp.ui.icons.add
import org.iesmurgi.contadorapp.ui.icons.refresh

@Composable
fun Contador(
    nombre: String,
    contador: String,
    onIncrementar: () -> Unit,
    onReset: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Text(text = "$nombre: $contador", fontSize = MaterialTheme.typography.bodyLarge.fontSize)
        Button(onClick = onIncrementar) {
            Icon(
                add,
                contentDescription = "Icono de suma",
                tint = MaterialTheme.colorScheme.onPrimary
            )
        }
        Button(onClick = onReset) {
            Icon(
                refresh,
                contentDescription = "Icono de refrescar",
                tint = MaterialTheme.colorScheme.onPrimary
            )
        }
    }
}