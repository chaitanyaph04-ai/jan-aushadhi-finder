package com.janaushadhi.finder.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "medicine_reminders")
data class ReminderEntity(
    @PrimaryKey val id: String,
    val medicineId: String,
    val medicineName: String,
    val genericName: String,
    val instructions: String,
    val timeLabel: String,
    val doseLabel: String,
    val repeatDays: String,
    val vibrate: Boolean
)
