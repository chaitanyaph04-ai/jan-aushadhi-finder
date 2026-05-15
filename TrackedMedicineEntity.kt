package com.janaushadhi.finder.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.janaushadhi.finder.data.Medicine

@Entity(tableName = "tracked_medicines")
data class TrackedMedicineEntity(
    @PrimaryKey val id: String = "",
    val brandName: String = "",
    val genericName: String = "",
    val brandedPrice: Double = 0.0,
    val genericPrice: Double = 0.0,
    val savingsPercent: Int = 0,
    val commonUse: String = "",
    val nextRefillDate: String = "" // Stored as ISO string
)

fun Medicine.toTrackedEntity(nextRefillDate: String): TrackedMedicineEntity {
    return TrackedMedicineEntity(
        id = id,
        brandName = brandName,
        genericName = genericName,
        brandedPrice = brandedPrice,
        genericPrice = genericPrice,
        savingsPercent = savingsPercent,
        commonUse = commonUse,
        nextRefillDate = nextRefillDate
    )
}
