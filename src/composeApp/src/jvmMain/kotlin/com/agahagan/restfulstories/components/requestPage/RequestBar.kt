package com.agahagan.restfulstories.components.requestPage

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.VerticalDivider
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.key.Key
import androidx.compose.ui.input.key.key
import androidx.compose.ui.input.key.onKeyEvent
import androidx.compose.ui.input.pointer.PointerIcon
import androidx.compose.ui.input.pointer.pointerHoverIcon
import androidx.compose.ui.unit.dp
import io.ktor.client.HttpClient
import io.ktor.client.engine.cio.CIO
import io.ktor.client.request.get
import io.ktor.client.request.request
import io.ktor.client.statement.bodyAsText
import io.ktor.http.HttpMethod
//import androidx.compose.material.Button
import java.awt.Cursor

@Composable
fun RequestBar(
    method: String,
    onMethodChanged: (String) -> Unit,
    address: String,
    onAddressChanged: (String) -> Unit,
    callback: () -> Unit,
    modifier: Modifier = Modifier
) {
    Row (
        modifier = modifier
            .fillMaxWidth()
            .height(28.dp)
            .border(1.dp, MaterialTheme.colorScheme.outline, shape = MaterialTheme.shapes.small)
    )
    {
        MethodSelector(value = method, onValueChange = { onMethodChanged(it) })

        VerticalDivider(color = MaterialTheme.colorScheme.outline)

        BasicTextField(
            value = address,
            onValueChange = { onAddressChanged(it) },
            modifier = Modifier
                .weight(1f)
                .padding(horizontal = 4.dp, vertical = 2.dp)
                .background(MaterialTheme.colorScheme.background)
                .onKeyEvent({
                    if (it.key == Key.Enter) {
                        callback()
                    }
                    true
                }),
            singleLine = true,
            textStyle = MaterialTheme.typography.bodyMedium
        )

        Button(
            onClick = { callback() },
            shape = MaterialTheme.shapes.extraSmall,
            modifier = modifier
                .width(80.dp)
                .fillMaxHeight()
                .pointerHoverIcon(PointerIcon(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR))),
            contentPadding = PaddingValues(horizontal = 2.dp, vertical = 0.dp),
        ) {
            Text(text = "Send", color = Color.White)
        }
    }
}