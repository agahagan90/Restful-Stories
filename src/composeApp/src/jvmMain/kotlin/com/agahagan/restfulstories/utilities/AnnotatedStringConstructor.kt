package com.agahagan.restfulstories.utilities

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.buildAnnotatedString
import kotlinx.serialization.json.Json
import kotlinx.serialization.json.JsonArray
import kotlinx.serialization.json.JsonElement
import kotlinx.serialization.json.JsonNull
import kotlinx.serialization.json.JsonObject
import kotlinx.serialization.json.JsonPrimitive

// Define colors for syntax highlighting
private val keyColor = Color(0xFF9876AA)      // Purple for keys
private val stringColor = Color(0xFF6A8759)   // Green for strings
private val numberColor = Color(0xFF6897BB)   // Blue for numbers
private val booleanColor = Color(0xFFCC7832)  // Orange for booleans
private val nullColor = Color(0xFFCC7832)     // Orange for null

fun convertJsonToAnnotatedString(json: String): AnnotatedString {
    if (json.isBlank()) return AnnotatedString("")

    return try {
        val jsonElement = Json.parseToJsonElement(json)
        buildAnnotatedString {
            appendJsonElement(jsonElement, indent = 0)
        }
    } catch (e: Exception) {
        AnnotatedString(json)
    }
}

private fun AnnotatedString.Builder.appendJsonElement(element: JsonElement, indent: Int = 0) {
    when (element) {
        is JsonNull -> append("null")
        is JsonPrimitive -> append()
        is JsonArray -> append("[")
        is JsonObject -> append("{")
    }
}