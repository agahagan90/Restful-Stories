package com.agahagan.restfulstories

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.agahagan.restfulstories.components.RequestBar
import com.agahagan.restfulstories.components.requestPage.RequestPage
import org.jetbrains.compose.resources.painterResource
import org.jetbrains.compose.ui.tooling.preview.Preview

import restfulstories.composeapp.generated.resources.Res
import restfulstories.composeapp.generated.resources.compose_multiplatform

@Composable
@Preview
fun App() {
    MaterialTheme {
        var selectedItem by remember { mutableStateOf("Item 1") }
        var navBarWidth by remember { mutableStateOf(200f) }

        Row(modifier = Modifier.fillMaxSize()) {
            // Side Navigation Bar
            RequestBar(
                startingWidth = 200f,
                items = listOf("Item 1", "Item 2", "Item 3"),
                selectedItem = selectedItem,
                onSelectedItemChanged = { selectedItem = it }
            )

            // Main Content Area
            //ContentPage(parameter = selectedItem)
            RequestPage(
                modifier = Modifier
                    //.safeContentPadding()
                    .fillMaxSize()
                    .background(MaterialTheme.colorScheme.background)
                    .padding(8.dp),
                param = selectedItem
            )
        }
    }
}

@Composable
fun ContentPage(parameter: String) {
    var showContent by remember { mutableStateOf(false) }
    Column(
        modifier = Modifier
            .background(MaterialTheme.colorScheme.primaryContainer)
            .safeContentPadding()
            .fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Text(
            text = "Current Selection: $parameter",
            style = MaterialTheme.typography.headlineMedium,
            modifier = Modifier.padding(16.dp)
        )
        Button(onClick = { showContent = !showContent }) {
            Text("Click me!")
        }
        AnimatedVisibility(showContent) {
            val greeting = remember { Greeting().greet() }
            Column(
                modifier = Modifier.fillMaxWidth(),
                horizontalAlignment = Alignment.CenterHorizontally,
            ) {
                Image(painterResource(Res.drawable.compose_multiplatform), null)
                Text("Compose: $greeting")
            }
        }
    }
}