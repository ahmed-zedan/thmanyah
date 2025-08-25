package com.thmanyah.core.utils

import java.text.SimpleDateFormat
import java.util.Locale
import java.util.TimeZone

fun formatTimestamp(isoString: String): String {
    return try {
        // Parse the ISO timestamp
        val inputFormat = SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss'Z'", Locale.getDefault())
        inputFormat.timeZone = TimeZone.getTimeZone("UTC") // Input is in UTC

        val date = inputFormat.parse(isoString)

        // Format for display (using device's default timezone)
        val outputFormat = SimpleDateFormat("MMMM dd, yyyy", Locale.getDefault())
        outputFormat.timeZone = TimeZone.getDefault() // Convert to user's timezone

        outputFormat.format(date)
    } catch (e: Exception) {
        // Fallback if parsing fails
        isoString
    }
}
