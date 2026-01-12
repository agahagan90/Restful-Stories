package com.agahagan.restfulstories.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectHorizontalDragGestures
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.input.pointer.PointerIcon
import androidx.compose.ui.input.pointer.pointerHoverIcon
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.unit.dp
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.graphics.Color
import java.awt.Cursor

@Composable
fun RequestBar(
    startingWidth: Float,
    items: Collection<String>,
    selectedItem: String,
    onSelectedItemChanged: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
    ) {
        var width by remember { mutableStateOf(startingWidth) }

        Column(
            modifier = Modifier
                .width(width.dp)
                .fillMaxHeight()
                .background(MaterialTheme.colorScheme.surfaceVariant)

        ) {
            /*for (item in items) NavigationRailItem(
                modifier = Modifier
                    .padding(vertical = 4.dp, horizontal = 0.dp)
                    .fillMaxWidth()
                    .background(MaterialTheme.colorScheme.surface)
                    .border(1.dp, MaterialTheme.colorScheme.outline),
                icon = { Text("1") },
                label = { Text(item) },
                alwaysShowLabel = true,
                selected = selectedItem == item,
                onClick = { onSelectedItemChanged(item) }
            )*/

            for (item in items) RouteRailItem(
                icon = { Text("GET", color = MaterialTheme.colorScheme.error) },
                label = { Text(item) },
                selected = selectedItem == item,
                onClick = { onSelectedItemChanged(item) }
            )
        }

        // Draggable right border
        Box(
            modifier = Modifier
                .width(2.dp)
                .fillMaxHeight()
                .offset(x = width.dp - 2.dp)
                .background(MaterialTheme.colorScheme.outline)
                .pointerHoverIcon(PointerIcon(Cursor.getPredefinedCursor(Cursor.E_RESIZE_CURSOR)))
                .pointerInput(Unit) {
                    detectHorizontalDragGestures { _, dragAmount ->
                        width = (width + dragAmount / density).coerceIn(80f, 400f)
                    }
                }
        )
    }
}

@Composable
fun RouteRailItem(
    icon: @Composable () -> Unit,
    label: @Composable () -> Unit,
    selected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
            .background(
                if (selected) MaterialTheme.colorScheme.primaryContainer
                else MaterialTheme.colorScheme.surfaceVariant
            )
            .border(0.5.dp, MaterialTheme.colorScheme.outline)
            .padding(horizontal = 8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        icon()
        Spacer(modifier = Modifier.width(8.dp))
        label()
    }
}