package com.janaushadhi.finder.data

import com.google.android.gms.maps.model.LatLng

data class Store(
    val id: String,
    val name: String,
    val address: String,
    val distanceKm: Double,
    val openNow: Boolean,
    val position: LatLng,
    val phoneNumber: String? = null,
    val placeId: String? = null
)
