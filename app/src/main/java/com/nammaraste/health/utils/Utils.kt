package com.nammaraste.health.utils

import android.graphics.Color
import java.text.SimpleDateFormat
import java.util.*

object Utils {

    fun formatTimestamp(timestamp: Long): String {
        val sdf = SimpleDateFormat("dd MMM yyyy, hh:mm a", Locale.getDefault())
        return sdf.format(Date(timestamp))
    }

    fun formatDate(dateString: String): String {
        return try {
            val inputFormat = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault())
            val outputFormat = SimpleDateFormat("dd MMM yyyy", Locale.getDefault())
            val date = inputFormat.parse(dateString)
            outputFormat.format(date!!)
        } catch (e: Exception) {
            dateString
        }
    }

    fun isWarrantyExpired(warrantyDate: String): Boolean {
        return try {
            val sdf = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault())
            val expiry = sdf.parse(warrantyDate)
            expiry!!.before(Date())
        } catch (e: Exception) {
            false
        }
    }

    fun isWarrantyExpiringSoon(warrantyDate: String): Boolean {
        return try {
            val sdf = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault())
            val expiry = sdf.parse(warrantyDate)
            val sixMonthsFromNow = Calendar.getInstance().apply {
                add(Calendar.MONTH, 6)
            }.time
            expiry!!.before(sixMonthsFromNow) && expiry.after(Date())
        } catch (e: Exception) {
            false
        }
    }

    fun getHealthColor(score: Int): Int {
        return when {
            score >= 70 -> Color.parseColor("#1D9E75")
            score >= 40 -> Color.parseColor("#BA7517")
            else -> Color.parseColor("#A32D2D")
        }
    }

    fun getHealthLabel(score: Int): String {
        return when {
            score >= 70 -> "Good"
            score >= 40 -> "At Risk"
            else -> "Critical"
        }
    }

    fun getDamageTypes(): List<String> {
        return listOf(
            "Pothole",
            "Surface Crack",
            "Water Logging",
            "Drain Blockage",
            "Road Erosion",
            "Speed Breaker Damage",
            "Shoulder Damage",
            "Other"
        )
    }

    fun getSeverityLevels(): List<String> {
        return listOf("Low", "Medium", "High", "Critical")
    }
}