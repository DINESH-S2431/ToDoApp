package com.example.todoapp.ui.util

import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

fun formatDue(millis: Long): String {
    val sdf = SimpleDateFormat("dd MMM, hh:mm a", Locale.getDefault())
    return sdf.format(Date(millis))
}