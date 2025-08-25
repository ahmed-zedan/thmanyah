package com.thmanyah.core.error

import com.thmanyah.R
import com.thmanyah.core.utils.TextResource
import java.io.IOException
import java.net.SocketTimeoutException

fun Throwable.toUiMessage(): TextResource {
    return when (this) {
        is SocketTimeoutException -> TextResource.fromStringId(R.string.connection_poor_error_msg)
        is IOException -> TextResource.fromStringId(R.string.connection_error_msg)
        else -> TextResource.fromStringId(R.string.general_error_msg)
    }
}
