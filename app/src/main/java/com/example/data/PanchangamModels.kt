package com.example.data

import androidx.annotation.StringRes
import com.example.R

enum class PanchangamStatus(
    val symbol: String,
    @param:StringRes val labelRes: Int
) {
    GOOD("✓", R.string.legend_good),
    BAD("X", R.string.legend_bad),
    AVERAGE("●", R.string.legend_average),
    FAIR("◆", R.string.legend_fair)
}

enum class InauspiciousPeriod(val label: String) {
    NONE("-"),
    RAHU("ராகு"),
    YEMA("எமன்")
}

enum class SlotFilter(@param:StringRes val labelRes: Int) {
    ALL(R.string.filter_all),
    GOOD_ONLY(R.string.filter_good_only),
    EXCLUDE_BAD(R.string.filter_exclude_bad)
}

data class TimeSlot(
    val slotIndex: Int,
    val timeLabel: String,
    val gowri: String,
    val hora: String,
    val specialPeriod: InauspiciousPeriod,
    val status: PanchangamStatus
)

data class DaySchedule(
    val dayIndex: Int, // 0 = Sunday .. 6 = Saturday
    val calendarDayOfWeek: Int, // java.util.Calendar.SUNDAY .. SATURDAY
    val dayName: String,
    val shortName: String,
    val soolam: String,
    val slots: List<TimeSlot>
)

data class MeaningEntry(
    val shortForm: String,
    val fullName: String,
    val meaning: String,
    val tone: PanchangamStatus? = null
)
