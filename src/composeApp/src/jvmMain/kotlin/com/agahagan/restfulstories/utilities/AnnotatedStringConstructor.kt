package com.agahagan.restfulstories.utilities

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.serialization.json.Json
import kotlinx.serialization.json.JsonArray
import kotlinx.serialization.json.JsonElement
import kotlinx.serialization.json.JsonNull
import kotlinx.serialization.json.JsonObject
import kotlinx.serialization.json.JsonPrimitive
import kotlinx.serialization.json.boolean
import kotlinx.serialization.json.booleanOrNull
import kotlinx.serialization.json.contentOrNull
import kotlinx.serialization.json.doubleOrNull
import kotlinx.serialization.json.longOrNull

// Define colors for syntax highlighting
private val bracketColor = Color(0xFF_dd872a)
private val keyColor = Color(0xFF_1eba84)
private val boolColor = Color(0xFF_07abea)
private val numberColor = Color(0xFF_ea7580)
private val stringColor = Color(0xFF_a68aee)
private val nullColor = Color(0xFF_df76ad)

fun convertJsonToAnnotatedString(json: String): AnnotatedString {
    if (json.isBlank()) return AnnotatedString("")

    return try {
        val jsonElement = Json.parseToJsonElement(json)
        buildAnnotatedString {
            withStyle(style = SpanStyle(fontSize = 16.sp)) {
                appendJsonElement(jsonElement, indent = 0)
            }
        }
    } catch (e: Exception) {
        AnnotatedString(json)
    }
}

private fun AnnotatedString.Builder.appendJsonElement(element: JsonElement, indent: Int = 0) {
    when (element) {
        is JsonPrimitive -> appendJsonPrimitive(element)
        is JsonArray -> append("[")
        is JsonObject -> appendJsonObject(element, indent)
    }
}

private fun AnnotatedString.Builder.appendJsonObject(jsonObject: JsonObject, indent: Int = 0) {
    appendBracket(true)

    jsonObject.entries.forEachIndexed { index, (key, value) ->
        append("\n")
        appendIndent(indent + 1)

        withStyle(style = SpanStyle(color = keyColor)) {
            append("\"$key\": ")
        }

        appendJsonElement(value, indent + 1)

        if (index < jsonObject.size - 1) appendComma()
    }

    append("\n")
    appendIndent(indent)
    appendBracket(false)
}

private fun AnnotatedString.Builder.appendJsonPrimitive(primitive: JsonPrimitive) {
    when (primitive) {
        is JsonNull -> {
            withStyle(style = SpanStyle(color = nullColor)) {
                append("null")
            }
        }

        else -> {
            val numberValue = primitive.longOrNull ?: primitive.doubleOrNull
            if (numberValue != null) {
                withStyle(style = SpanStyle(color = numberColor)) {
                    append(numberValue.toString())
                }

                return
            }

            val boolValue = primitive.booleanOrNull
            if (boolValue != null) {
                withStyle(style = SpanStyle(color = boolColor)) {
                    append(boolValue.toString())
                }

                return
            }

            if (primitive.isString) {
                withStyle(style = SpanStyle(color = stringColor)) {
                    append(primitive.toString())
                }

                return
            }
        }
    }
}

private fun AnnotatedString.Builder.appendIndent(indent: Int) {
    append(" ".repeat(indent * 4))
}

private fun AnnotatedString.Builder.appendComma() {
    withStyle(style = SpanStyle(color = bracketColor)) {
        append(",")
    }
}

private fun AnnotatedString.Builder.appendBracket(open: Boolean) {
    withStyle(style = SpanStyle(color = bracketColor)) {
        append(if (open) "{" else "}")
    }
}