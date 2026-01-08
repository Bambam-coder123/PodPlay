package com.example.podplay.util

import java.text.SimpleDateFormat
import java.util.Locale

object DateUtils {
    private val inputFormat = SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss'Z'", Locale.US)
    private val outputFormat = SimpleDateFormat("MMM dd, yyyy", Locale.US)

    fun jsonDateToShortDate(date: String): String {
        return try {
            val parsedDate = inputFormat.parse(date)
            outputFormat.format(parsedDate!!)
        } catch (e: Exception) {
            ""
        }
    }
}