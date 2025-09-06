package com.presentation.screen.home


import kotlinx.datetime.Instant
import kotlinx.datetime.Month
import kotlinx.datetime.TimeZone
import kotlinx.datetime.toLocalDateTime
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Date
import java.util.Locale

fun formatDate(millis: Long): String {
    val instant = Instant.fromEpochMilliseconds(millis)
    val date = instant.toLocalDateTime(TimeZone.currentSystemDefault()).date

    val day = date.dayOfMonth
    val month = getMonthName(date.month)

    return "$month ${"%02d".format(day)}"
}
private fun getMonthName(month: Month): String {
    return when (month) {
        Month.JANUARY -> "January"
        Month.FEBRUARY -> "February"
        Month.MARCH -> "March"
        Month.APRIL -> "April"
        Month.MAY -> "May"
        Month.JUNE -> "June"
        Month.JULY -> "July"
        Month.AUGUST -> "August"
        Month.SEPTEMBER -> "September"
        Month.OCTOBER -> "October"
        Month.NOVEMBER -> "November"
        Month.DECEMBER -> "December"
    }
}fun formatTimestamp(timestamp: Long): String {
    val calendar = Calendar.getInstance()
    val today = Calendar.getInstance().apply {
        set(Calendar.HOUR_OF_DAY, 0)
        set(Calendar.MINUTE, 0)
        set(Calendar.SECOND, 0)
        set(Calendar.MILLISECOND, 0)
    }

    val yesterday = Calendar.getInstance().apply {
        timeInMillis = today.timeInMillis
        add(Calendar.DAY_OF_YEAR, -1)
    }

    calendar.timeInMillis = timestamp

    val timeFormat = SimpleDateFormat("hh:mm a", Locale.getDefault())
    val time = timeFormat.format(Date(timestamp))

    return when {
        calendar.timeInMillis >= today.timeInMillis -> "Today, $time"
        calendar.timeInMillis >= yesterday.timeInMillis -> "Yesterday, $time"
        else -> {
            val dateFormat = SimpleDateFormat("dd MMM, hh:mm a", Locale.getDefault())
            dateFormat.format(Date(timestamp))
        }
    }
}
