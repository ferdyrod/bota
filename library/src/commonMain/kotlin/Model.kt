package com.eltonkola.bota

import androidx.compose.ui.graphics.Color

data class CountryPath(
    val id: String,
    val name: String,
    val paths: List<String>,
    val fillColor: Color? = null
)


data class Country(
    val id: String,
    val name: String
)
