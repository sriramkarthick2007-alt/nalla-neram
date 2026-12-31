package com.example.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.DaySchedule
import com.example.data.PanchangamData
import com.example.data.SlotFilter
import com.example.data.TimeSlot
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.isActive
import kotlinx.coroutines.launch
import java.util.Calendar
import java.util.Locale

data class PanchangamUiState(
    val days: List<DaySchedule> = PanchangamData.days,
    val todayDayIndex: Int = 0,
    val selectedDayIndex: Int = 0,
    val currentSlotIndex: Int = 0,
    val isDaytimeCycle: Boolean = true,
    val formattedTime: String = "",
    val selectedFilter: SlotFilter = SlotFilter.ALL,
    val isMeaningGuideOpen: Boolean = false,
    val expandedSlotKey: String? = null
) {
    val todaySchedule: DaySchedule
        get() = days.getOrElse(todayDayIndex) { days.first() }

    val selectedSchedule: DaySchedule
        get() = days.getOrElse(selectedDayIndex) { days.first() }

    val currentActiveSlot: TimeSlot
        get() = todaySchedule.slots.getOrElse(currentSlotIndex) { todaySchedule.slots.first() }
}

class PanchangamViewModel : ViewModel() {

    private val initialSnapshot = readDeviceClockSnapshot()

    private val _uiState = MutableStateFlow(
        PanchangamUiState(
            todayDayIndex = initialSnapshot.dayIndex,
            selectedDayIndex = initialSnapshot.dayIndex,
            currentSlotIndex = initialSnapshot.slotIndex,
            isDaytimeCycle = initialSnapshot.isDaytime,
            formattedTime = initialSnapshot.formattedTime
        )
    )
    val uiState: StateFlow<PanchangamUiState> = _uiState.asStateFlow()

    init {
        viewModelScope.launch {
            while (isActive) {
                delay(15_000L)
                refreshClock()
            }
        }
    }

    fun refreshClock() {
        val snap = readDeviceClockSnapshot()
        _uiState.update { state ->
            state.copy(
                todayDayIndex = snap.dayIndex,
                currentSlotIndex = snap.slotIndex,
                isDaytimeCycle = snap.isDaytime,
                formattedTime = snap.formattedTime
            )
        }
    }

    fun selectDay(index: Int) {
        val coerced = index.coerceIn(0, PanchangamData.days.lastIndex)
        _uiState.update { it.copy(selectedDayIndex = coerced) }
    }

    fun selectFilter(filter: SlotFilter) {
        _uiState.update { it.copy(selectedFilter = filter) }
    }

    fun openMeaningGuide() {
        _uiState.update { it.copy(isMeaningGuideOpen = true) }
    }

    fun closeMeaningGuide() {
        _uiState.update { it.copy(isMeaningGuideOpen = false) }
    }

    fun toggleExpandedSlot(dayIndex: Int, slotIndex: Int) {
        val key = "${dayIndex}_$slotIndex"
        _uiState.update { state ->
            state.copy(expandedSlotKey = if (state.expandedSlotKey == key) null else key)
        }
    }

    private data class ClockSnapshot(
        val dayIndex: Int,
        val slotIndex: Int,
        val isDaytime: Boolean,
        val formattedTime: String
    )

    private fun readDeviceClockSnapshot(): ClockSnapshot {
        val cal = Calendar.getInstance()
        val hour24 = cal.get(Calendar.HOUR_OF_DAY)
        val minute = cal.get(Calendar.MINUTE)
        val dayIndex = PanchangamData.dayIndexFromCalendar(cal.get(Calendar.DAY_OF_WEEK))
        val slotIndex = PanchangamData.computeSlotIndex(hour24, minute)
        val isDaytime = PanchangamData.isDaytimeCycle(hour24)

        val hour12 = when {
            hour24 == 0 -> 12
            hour24 > 12 -> hour24 - 12
            else -> hour24
        }
        val amPmTamil = if (hour24 < 12) "காலை" else "மாலை"
        val timeText = String.format(Locale.US, "%s %d:%02d", amPmTamil, hour12, minute)

        return ClockSnapshot(
            dayIndex = dayIndex,
            slotIndex = slotIndex,
            isDaytime = isDaytime,
            formattedTime = timeText
        )
    }
}
