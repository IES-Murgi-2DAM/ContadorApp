package org.iesmurgi.contadorapp.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import org.iesmurgi.contadorapp.R
import org.iesmurgi.contadorapp.ui.icons.add
import org.iesmurgi.contadorapp.ui.icons.refresh

@Composable
fun Contador(
    id: String,
    contador: String,
    incremento: String,
    onIncrementoChange: (String) -> Unit,
    onIncrementar: () -> Unit,
    onReset: () -> Unit,
    modifier: Modifier = Modifier
) {
    val hasError = incremento.toIntOrNull() == null || incremento.toInt() <= 0

    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Text(text = "Contador $id: $contador", fontSize = MaterialTheme.typography.bodyLarge.fontSize)
        OutlinedTextField(
            modifier = Modifier
                .fillMaxWidth(0.6f)
                .align(Alignment.CenterHorizontally),
            value = incremento,
            onValueChange = onIncrementoChange,
            label = { Text("Incremento $id") },
            singleLine = true,
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            isError = hasError,
            supportingText = {
                if (hasError) {
                    Text(stringResource(R.string.increment_support_text))
                }
            }
        )
        Button(enabled = !hasError, onClick = onIncrementar) {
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