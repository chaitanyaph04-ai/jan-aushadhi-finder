package com.janaushadhi.finder.data

import com.google.android.gms.maps.model.LatLng

object StoreRepository {
    private val stores = listOf(
        Store("store-001", "PMBJP Kendra Connaught Place", "Block F, Connaught Place, New Delhi", 1.3, true, LatLng(28.6328, 77.2197)),
        Store("store-002", "Jan Aushadhi Kendra Mandi House", "Mandi House Circle, New Delhi", 2.6, true, LatLng(28.6250, 77.2342)),
        Store("store-003", "PMBJP Kendra Karol Bagh", "Ajmal Khan Road, Karol Bagh", 5.8, false, LatLng(28.6516, 77.1906)),
        Store("store-004", "Jan Aushadhi Store Lajpat Nagar", "Central Market, Lajpat Nagar II", 8.2, true, LatLng(28.5677, 77.2433)),
        Store("store-005", "PMBJP Kendra AIIMS", "Ansari Nagar East, near AIIMS", 9.6, true, LatLng(28.5672, 77.2100))
    )

    fun withinRadius(radiusKm: Double): List<Store> = stores.filter { it.distanceKm <= radiusKm }

    fun all(): List<Store> = stores

    fun simulatedAvailability(storeId: String, medicineId: String): Boolean {
        return (storeId.hashCode() + medicineId.hashCode()).mod(4) != 0
    }
}
