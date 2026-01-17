package com.agahagan.restfulstories.components.requestPage

import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.BasicText
import androidx.compose.material.Divider
import androidx.compose.material.Text
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.agahagan.restfulstories.utilities.convertJsonToAnnotatedString
import io.ktor.client.HttpClient
import io.ktor.client.engine.cio.CIO
import io.ktor.client.request.get
import io.ktor.client.statement.bodyAsText
import kotlinx.coroutines.launch

@Composable
fun RequestPage(param: String, modifier: Modifier = Modifier) {
    var method by remember { mutableStateOf("GET") }
    var address by remember { mutableStateOf("http://localhost:8080") }

    var response by remember { mutableStateOf("") }
    val responseFormatted = derivedStateOf { convertJsonToAnnotatedString(response) }

    val client = remember { HttpClient(CIO) }
    val scope = rememberCoroutineScope()

    DisposableEffect(Unit) {
        onDispose { client.close() }
    }

    fun onValueChange(value: String) {
        address = value
    }

    fun onMethodChange(value: String) {
        method = value
    }

    suspend fun onCallback() {
        val request = client.get(address)
        response = request.bodyAsText()
    }

    Column(
        modifier = modifier
    ) {
        RequestBar(
            method = method,
            onMethodChanged = { onMethodChange(it) },
            address = address,
            onAddressChanged = { onValueChange(it) },
            callback = { scope.launch { onCallback() } }
        )

        Divider(color = MaterialTheme.colorScheme.outline, modifier = Modifier.padding(vertical = 8.dp))

        BasicText(
            responseFormatted.value,
            modifier = Modifier
                .fillMaxSize()
                .border(1.dp, MaterialTheme.colorScheme.outline)
                .padding(8.dp)
        )
    }
}