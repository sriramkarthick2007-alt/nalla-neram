package com.example.ui.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.data.PanchangamStatus

@Immutable
data class PanchangamExtendedColors(
    val royalMaroon: Color,
    val deepMaroon: Color,
    val softMaroon: Color,
    val templeGold: Color,
    val brightGold: Color,
    val paleGold: Color,
    val goldBorder: Color,
    val goldHighlightBg: Color,
    val goldHighlightBorder: Color,
    val silkCreamBg: Color,
    val parchmentCard: Color,
    val zebraRowCream: Color,
    val creamDivider: Color,
    val warmOnMaroon: Color,
    val maroonInk: Color,
    val maroonMuted: Color,
    val subtleBrown: Color,
    val onGoldDark: Color,
    val statusGood: Color,
    val statusGoodBg: Color,
    val statusGoodBorder: Color,
    val statusBad: Color,
    val statusBadBg: Color,
    val statusBadBorder: Color,
    val statusAverage: Color,
    val statusAverageBg: Color,
    val statusAverageBorder: Color,
    val statusFair: Color,
    val statusFairBg: Color,
    val statusFairBorder: Color,
    val alertRahuBg: Color,
    val alertYemaBg: Color,
    val alertRowTint: Color
) {
    fun statusForeground(status: PanchangamStatus): Color = when (status) {
        PanchangamStatus.GOOD -> statusGood
        PanchangamStatus.BAD -> statusBad
        PanchangamStatus.AVERAGE -> statusAverage
        PanchangamStatus.FAIR -> statusFair
    }

    fun statusBackground(status: PanchangamStatus): Color = when (status) {
        PanchangamStatus.GOOD -> statusGoodBg
        PanchangamStatus.BAD -> statusBadBg
        PanchangamStatus.AVERAGE -> statusAverageBg
        PanchangamStatus.FAIR -> statusFairBg
    }

    fun statusBorder(status: PanchangamStatus): Color = when (status) {
        PanchangamStatus.GOOD -> statusGoodBorder
        PanchangamStatus.BAD -> statusBadBorder
        PanchangamStatus.AVERAGE -> statusAverageBorder
        PanchangamStatus.FAIR -> statusFairBorder
    }
}

val DefaultPanchangamColors = PanchangamExtendedColors(
    royalMaroon = RoyalMaroon,
    deepMaroon = DeepMaroon,
    softMaroon = SoftMaroonContainer,
    templeGold = TempleGold,
    brightGold = BrightGold,
    paleGold = PaleGold,
    goldBorder = GoldBorder,
    goldHighlightBg = GoldHighlightBg,
    goldHighlightBorder = GoldHighlightBorder,
    silkCreamBg = SilkCreamBg,
    parchmentCard = ParchmentCard,
    zebraRowCream = ZebraRowCream,
    creamDivider = CreamDivider,
    warmOnMaroon = WarmOnMaroon,
    maroonInk = MaroonInk,
    maroonMuted = MaroonMuted,
    subtleBrown = SubtleBrown,
    onGoldDark = OnGoldDark,
    statusGood = StatusGoodGreen,
    statusGoodBg = StatusGoodBg,
    statusGoodBorder = StatusGoodBorder,
    statusBad = StatusBadRed,
    statusBadBg = StatusBadBg,
    statusBadBorder = StatusBadBorder,
    statusAverage = StatusAverageBlue,
    statusAverageBg = StatusAverageBg,
    statusAverageBorder = StatusAverageBorder,
    statusFair = StatusFairOrange,
    statusFairBg = StatusFairBg,
    statusFairBorder = StatusFairBorder,
    alertRahuBg = AlertRahuBg,
    alertYemaBg = AlertYemaBg,
    alertRowTint = AlertRowTint
)

val LocalPanchangamColors = staticCompositionLocalOf { DefaultPanchangamColors }

private val PanchangamColorScheme = lightColorScheme(
    primary = RoyalMaroon,
    onPrimary = WarmOnMaroon,
    primaryContainer = SoftMaroonContainer,
    onPrimaryContainer = PaleGold,
    secondary = TempleGold,
    onSecondary = OnGoldDark,
    secondaryContainer = GoldHighlightBg,
    onSecondaryContainer = MaroonInk,
    tertiary = StatusGoodGreen,
    onTertiary = Color.White,
    background = SilkCreamBg,
    onBackground = MaroonInk,
    surface = ParchmentCard,
    onSurface = MaroonInk,
    surfaceVariant = ZebraRowCream,
    onSurfaceVariant = MaroonMuted,
    outline = GoldBorder,
    outlineVariant = CreamDivider,
    error = StatusBadRed,
    onError = Color.White,
    errorContainer = StatusBadBg,
    onErrorContainer = StatusBadRed
)

private val PanchangamShapes = Shapes(
    small = RoundedCornerShape(10.dp),
    medium = RoundedCornerShape(16.dp),
    large = RoundedCornerShape(22.dp),
    extraLarge = RoundedCornerShape(28.dp)
)

@Composable
fun GowriPanchangamTheme(
    content: @Composable () -> Unit
) {
    CompositionLocalProvider(
        LocalPanchangamColors provides DefaultPanchangamColors
    ) {
        MaterialTheme(
            colorScheme = PanchangamColorScheme,
            typography = AppTypography,
            shapes = PanchangamShapes,
            content = content
        )
    }
}

object PanchangamTheme {
    val colors: PanchangamExtendedColors
        @Composable get() = LocalPanchangamColors.current
}
