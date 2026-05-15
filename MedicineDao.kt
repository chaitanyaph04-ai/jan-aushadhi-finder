package com.janaushadhi.finder.data.local

import androidx.room.*
import kotlinx.coroutines.flow.Flow

@Dao
interface MedicineDao {
    @Query("SELECT * FROM tracked_medicines ORDER BY nextRefillDate ASC")
    fun getAllTrackedMedicines(): Flow<List<TrackedMedicineEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertMedicine(medicine: TrackedMedicineEntity)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertMedicines(medicines: List<TrackedMedicineEntity>)

    @Query("UPDATE tracked_medicines SET nextRefillDate = :newDate WHERE id = :id")
    suspend fun updateRefillDate(id: String, newDate: String)

    @Delete
    suspend fun deleteMedicine(medicine: TrackedMedicineEntity)
}
