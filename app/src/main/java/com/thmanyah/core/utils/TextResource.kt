package com.thmanyah.core.utils

import androidx.annotation.StringRes
import androidx.compose.runtime.Composable
import androidx.compose.ui.res.stringResource

sealed class TextResource {

    @Composable
    abstract fun asString(): String

    companion object {
        fun fromText(text: String): TextResource = StringResource(text)

        fun fromStringId(@StringRes id: Int): TextResource = IdResource(id)
    }
}

private data class StringResource(
    val text: String,
) : TextResource() {

    @Composable
    override fun asString(): String {
        return text
    }
}

private data class IdResource(
    @StringRes val id: Int,
) : TextResource() {

    @Composable
    override fun asString(): String {
        return stringResource(id)
    }
}
