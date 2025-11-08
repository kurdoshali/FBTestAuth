package com.example.fbtestauth

import java.io.Serializable


data class YelpBusiness(
    val restaurantName: String="",
    val category:String="",
    val rating: Double=0.0,
    val icon: String="",
    val url: String=""
): Serializable
