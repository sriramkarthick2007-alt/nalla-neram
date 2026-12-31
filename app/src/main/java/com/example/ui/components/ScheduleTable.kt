package com.example.ui.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.shrinkVertically
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.FilterAltOff
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.data.DaySchedule
import com.example.data.InauspiciousPeriod
import com.example.data.PanchangamData
import com.example.data.PanchangamStatus
import com.example.data.TimeSlot
import com.example.ui.theme.PanchangamTheme

@Composable
fun DayScheduleHeader(
    daySchedule: DaySchedule,
    isToday: Boolean,
    visibleCount: Int,
    modifier: Modifier = Modifier
) {
    val colors = PanchangamTheme.colors
    val goodCount = daySchedule.slots.count { it.status == PanchangamStatus.GOOD }
    val badCount = daySchedule.slots.count { it.status == PanchangamStatus.BAD }

    Column(
        modifier = modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Text(
                        text = "${daySchedule.dayName} (${daySchedule.soolam})",
                        style = MaterialTheme.typography.titleLarge.copy(
                            color = colors.royalMaroon
                        )
                    )
                    if (isToday) {
                        Surface(
                            shape = RoundedCornerShape(50),
                            color = colors.goldHighlightBg,
                            border = BorderStroke(1.dp, colors.templeGold)
                        ) {
                            Text(
                                text = stringResource(R.string.badge_today),
                                style = MaterialTheme.typography.labelSmall.copy(
                                    color = colors.royalMaroon,
                                    fontWeight = FontWeight.Bold
                                ),
                                modifier = Modifier.padding(horizontal = 7.dp, vertical = 2.dp)
                            )
                        }
                    }
                }
                Text(
                    text = "${stringResource(R.string.soolam_prefix)}: ${daySchedule.soolam}  •  ${
                        stringResource(R.string.slot_count_format, visibleCount)
                    }",
                    style = MaterialTheme.typography.bodySmall.copy(
                        color = colors.subtleBrown
                    )
                )
            }

            Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                MiniCountPill(
                    symbol = "✓",
                    count = goodCount,
                    fg = colors.statusGood,
                    bg = colors.statusGoodBg,
                    border = colors.statusGoodBorder
                )
                MiniCountPill(
                    symbol = "X",
                    count = badCount,
                    fg = colors.statusBad,
                    bg = colors.statusBadBg,
                    border = colors.statusBadBorder
                )
            }
        }

        // Table Column Header Bar
        Surface(
            shape = RoundedCornerShape(topStart = 14.dp, topEnd = 14.dp),
            color = colors.royalMaroon,
            modifier = Modifier.fillMaxWidth()
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 10.dp, vertical = 10.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = stringResource(R.string.col_time),
                    style = MaterialTheme.typography.labelSmall.copy(
                        fontWeight = FontWeight.Bold,
                        color = colors.paleGold
                    ),
                    modifier = Modifier.weight(1.35f)
                )
                Text(
                    text = stringResource(R.string.col_gowri),
                    style = MaterialTheme.typography.labelSmall.copy(
                        fontWeight = FontWeight.Bold,
                        color = colors.paleGold
                    ),
                    textAlign = TextAlign.Center,
                    modifier = Modifier.weight(0.95f)
                )
                Text(
                    text = stringResource(R.string.col_hora),
                    style = MaterialTheme.typography.labelSmall.copy(
                        fontWeight = FontWeight.Bold,
                        color = colors.paleGold
                    ),
                    textAlign = TextAlign.Center,
                    modifier = Modifier.weight(1.05f)
                )
                Text(
                    text = stringResource(R.string.col_rahu_yema),
                    style = MaterialTheme.typography.labelSmall.copy(
                        fontWeight = FontWeight.Bold,
                        color = colors.paleGold
                    ),
                    textAlign = TextAlign.Center,
                    modifier = Modifier.weight(0.88f)
                )
                Text(
                    text = stringResource(R.string.col_status),
                    style = MaterialTheme.typography.labelSmall.copy(
                        fontWeight = FontWeight.Bold,
                        color = colors.paleGold
                    ),
                    textAlign = TextAlign.Center,
                    modifier = Modifier.weight(0.62f)
                )
            }
        }
    }
}

@Composable
private fun MiniCountPill(
    symbol: String,
    count: Int,
    fg: Color,
    bg: Color,
    border: Color
) {
    Surface(
        shape = RoundedCornerShape(8.dp),
        color = bg,
        border = BorderStroke(0.8.dp, border)
    ) {
        Text(
            text = "$symbol $count",
            style = MaterialTheme.typography.labelSmall.copy(
                color = fg,
                fontWeight = FontWeight.Bold
            ),
            modifier = Modifier.padding(horizontal = 7.dp, vertical = 3.dp)
        )
    }
}

@Composable
fun TimeSlotRow(
    slot: TimeSlot,
    dayIndex: Int,
    isEvenRow: Boolean,
    isCurrentActive: Boolean,
    isExpanded: Boolean,
    isLastRow: Boolean,
    onToggleExpand: () -> Unit,
    modifier: Modifier = Modifier
) {
    val colors = PanchangamTheme.colors
    val hasSpecialAlert = slot.specialPeriod != InauspiciousPeriod.NONE
    val statusFg = colors.statusForeground(slot.status)
    val statusBg = colors.statusBackground(slot.status)
    val statusBorder = colors.statusBorder(slot.status)

    val rowBg = when {
        isCurrentActive -> colors.goldHighlightBg
        hasSpecialAlert -> colors.alertRowTint
        isEvenRow -> colors.parchmentCard
        else -> colors.zebraRowCream
    }

    val shape = if (isLastRow) {
        RoundedCornerShape(bottomStart = 14.dp, bottomEnd = 14.dp)
    } else {
        RoundedCornerShape(0.dp)
    }

    Column(
        modifier = modifier
            .fillMaxWidth()
            .clip(shape)
            .background(rowBg)
            .then(
                if (isCurrentActive) {
                    Modifier.border(1.8.dp, colors.goldHighlightBorder, shape)
                } else {
                    Modifier
                }
            )
            .clickable(role = Role.Button, onClick = onToggleExpand)
            .testTag("slot_row_${dayIndex}_${slot.slotIndex}")
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .heightIn(min = 50.dp)
                .padding(horizontal = 10.dp, vertical = 8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Active Indicator Bar + Time Label
            Column(
                modifier = Modifier.weight(1.35f),
                verticalArrangement = Arrangement.Center
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(5.dp)
                ) {
                    if (isCurrentActive) {
                        Box(
                            modifier = Modifier
                                .width(3.5.dp)
                                .height(18.dp)
                                .clip(RoundedCornerShape(2.dp))
                                .background(colors.royalMaroon)
                        )
                    }
                    Text(
                        text = slot.timeLabel,
                        style = MaterialTheme.typography.bodyMedium.copy(
                            fontWeight = if (isCurrentActive) FontWeight.Bold else FontWeight.SemiBold,
                            color = if (isCurrentActive) colors.royalMaroon else colors.maroonInk,
                            fontSize = 12.5.sp
                        ),
                        maxLines = 1
                    )
                }
                if (isCurrentActive) {
                    Spacer(modifier = Modifier.height(2.dp))
                    Surface(
                        shape = RoundedCornerShape(4.dp),
                        color = colors.royalMaroon
                    ) {
                        Text(
                            text = stringResource(R.string.badge_now),
                            style = MaterialTheme.typography.labelSmall.copy(
                                color = colors.paleGold,
                                fontWeight = FontWeight.Bold,
                                fontSize = 9.5.sp
                            ),
                            modifier = Modifier.padding(horizontal = 5.dp, vertical = 1.dp)
                        )
                    }
                }
            }

            // Gowri
            Text(
                text = slot.gowri,
                style = MaterialTheme.typography.bodyMedium.copy(
                    fontWeight = if (isCurrentActive) FontWeight.Bold else FontWeight.SemiBold,
                    color = colors.maroonInk,
                    fontSize = 12.5.sp
                ),
                textAlign = TextAlign.Center,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
                modifier = Modifier.weight(0.95f)
            )

            // Hora
            Text(
                text = slot.hora,
                style = MaterialTheme.typography.bodyMedium.copy(
                    fontWeight = if (isCurrentActive) FontWeight.Bold else FontWeight.Normal,
                    color = colors.maroonMuted,
                    fontSize = 12.sp
                ),
                textAlign = TextAlign.Center,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
                modifier = Modifier.weight(1.05f)
            )

            // Rahu / Yema Badge
            Box(
                modifier = Modifier.weight(0.88f),
                contentAlignment = Alignment.Center
            ) {
                if (hasSpecialAlert) {
                    Surface(
                        shape = RoundedCornerShape(50),
                        color = if (slot.specialPeriod == InauspiciousPeriod.RAHU) {
                            colors.alertRahuBg
                        } else {
                            colors.alertYemaBg
                        }
                    ) {
                        Text(
                            text = slot.specialPeriod.label,
                            style = MaterialTheme.typography.labelSmall.copy(
                                color = Color.White,
                                fontWeight = FontWeight.Bold,
                                fontSize = 10.5.sp
                            ),
                            maxLines = 1,
                            modifier = Modifier.padding(horizontal = 7.dp, vertical = 2.dp)
                        )
                    }
                } else {
                    Text(
                        text = "-",
                        style = MaterialTheme.typography.bodySmall.copy(
                            color = colors.subtleBrown.copy(alpha = 0.6f)
                        ),
                        textAlign = TextAlign.Center
                    )
                }
            }

            // Status Badge
            Box(
                modifier = Modifier.weight(0.62f),
                contentAlignment = Alignment.Center
            ) {
                Surface(
                    shape = RoundedCornerShape(8.dp),
                    color = statusBg,
                    border = BorderStroke(1.dp, statusBorder),
                    modifier = Modifier.size(30.dp)
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Text(
                            text = slot.status.symbol,
                            fontSize = 14.sp,
                            fontWeight = FontWeight.Bold,
                            color = statusFg,
                            textAlign = TextAlign.Center
                        )
                    }
                }
            }
        }

        // Expandable inline quick meaning panel on tap
        AnimatedVisibility(
            visible = isExpanded,
            enter = expandVertically() + fadeIn(),
            exit = shrinkVertically() + fadeOut()
        ) {
            val gowriInfo = PanchangamData.gowriMeaningFor(slot.gowri)
            val horaInfo = PanchangamData.horaMeaningFor(slot.hora)
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(colors.royalMaroon.copy(alpha = 0.04f))
                    .padding(horizontal = 14.dp, vertical = 8.dp),
                verticalArrangement = Arrangement.spacedBy(3.dp)
            ) {
                Text(
                    text = "${stringResource(slot.status.labelRes)} (${slot.status.symbol})",
                    style = MaterialTheme.typography.labelSmall.copy(
                        color = statusFg,
                        fontWeight = FontWeight.Bold
                    )
                )
                if (gowriInfo != null) {
                    Text(
                        text = "${gowriInfo.shortForm} (${gowriInfo.fullName}): ${gowriInfo.meaning}",
                        style = MaterialTheme.typography.bodySmall.copy(
                            color = colors.maroonInk
                        )
                    )
                }
                if (horaInfo != null) {
                    Text(
                        text = "${horaInfo.shortForm} (${horaInfo.fullName}): ${horaInfo.meaning}",
                        style = MaterialTheme.typography.bodySmall.copy(
                            color = colors.maroonMuted
                        )
                    )
                }
            }
        }

        if (!isLastRow && !isCurrentActive) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(0.75.dp)
                    .background(colors.creamDivider)
            )
        }
    }
}

@Composable
fun EmptyFilteredState(
    modifier: Modifier = Modifier
) {
    val colors = PanchangamTheme.colors
    Surface(
        shape = RoundedCornerShape(bottomStart = 14.dp, bottomEnd = 14.dp),
        color = colors.parchmentCard,
        border = BorderStroke(1.dp, colors.creamDivider),
        modifier = modifier.fillMaxWidth()
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(32.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Icon(
                imageVector = Icons.Outlined.FilterAltOff,
                contentDescription = null,
                tint = colors.templeGold,
                modifier = Modifier.size(36.dp)
            )
            Text(
                text = stringResource(R.string.empty_filter_title),
                style = MaterialTheme.typography.titleSmall.copy(
                    color = colors.maroonInk
                ),
                textAlign = TextAlign.Center
            )
            Text(
                text = stringResource(R.string.empty_filter_subtitle),
                style = MaterialTheme.typography.bodySmall.copy(
                    color = colors.subtleBrown
                ),
                textAlign = TextAlign.Center
            )
        }
    }
}
