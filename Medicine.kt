package com.janaushadhi.finder.data

data class Medicine(
    val id: String,
    val brandName: String,
    val genericName: String,
    val saltName: String,
    val brandedPrice: Double,
    val genericPrice: Double,
    val commonUse: String,
    val category: String
) {
    val savingsAmount: Double = brandedPrice - genericPrice
    val savingsPercent: Int = ((savingsAmount / brandedPrice) * 100).toInt()
}
