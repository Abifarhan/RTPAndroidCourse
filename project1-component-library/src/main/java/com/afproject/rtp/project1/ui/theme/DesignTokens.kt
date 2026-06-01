package com.afproject.rtp.project1.ui.theme

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

/**
 * Design Tokens — centralized style values for the component library.
 *
 * Atomic Design relies on a single source of truth for spacing, radius,
 * elevation, and semantic colors so every component stays consistent.
 */
object Spacing {
    val XS = 4.dp
    val SM = 8.dp
    val MD = 16.dp
    val LG = 24.dp
    val XL = 32.dp
}

object Radius {
    val SM = 4.dp
    val MD = 8.dp
    val LG = 16.dp
    val Pill = 999.dp
}

object Elevation {
    val None = 0.dp
    val SM = 2.dp
    val MD = 6.dp
    val LG = 12.dp
}

/**
 * Semantic status colors used by badges, transaction states, etc.
 * Each status carries a [container] (background) and [content] (text/icon) color.
 */
enum class StatusType { Success, Error, Warning, Info, Neutral }

data class StatusColors(val container: Color, val content: Color)

object StatusPalette {
    fun colors(type: StatusType): StatusColors = when (type) {
        StatusType.Success -> StatusColors(Color(0xFFE6F4EA), Color(0xFF1E7E34))
        StatusType.Error -> StatusColors(Color(0xFFFCE8E6), Color(0xFFC5221F))
        StatusType.Warning -> StatusColors(Color(0xFFFEF7E0), Color(0xFF9A6700))
        StatusType.Info -> StatusColors(Color(0xFFE8F0FE), Color(0xFF1A73E8))
        StatusType.Neutral -> StatusColors(Color(0xFFECEFF1), Color(0xFF455A64))
    }
}

