package com.example.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.MyLocation
import androidx.compose.material.icons.outlined.WarningAmber
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.data.DaySchedule
import com.example.data.InauspiciousPeriod
import com.example.data.PanchangamData
import com.example.data.TimeSlot
import com.example.ui.theme.PanchangamTheme

@Composable
fun CurrentSlotSpotlight(
    todaySchedule: DaySchedule,
    activeSlot: TimeSlot,
    isDaytimeCycle: Boolean,
    isViewingToday: Boolean,
    onJumpToTodayNow: () -> Unit,
    modifier: Modifier = Modifier
) {
    val colors = PanchangamTheme.colors
    val statusFg = colors.statusForeground(activeSlot.status)
    val statusBg = colors.statusBackground(activeSlot.status)
    val statusBorder = colors.statusBorder(activeSlot.status)
    val gowriInfo = PanchangamData.gowriMeaningFor(activeSlot.gowri)
    val horaInfo = PanchangamData.horaMeaningFor(activeSlot.hora)

    Surface(
        shape = RoundedCornerShape(18.dp),
        border = BorderStroke(1.5.dp, colors.goldHighlightBorder),
        shadowElevation = 2.dp,
        color = colors.parchmentCard,
        modifier = modifier
            .fillMaxWidth()
            .testTag("current_slot_spotlight")
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(
                    Brush.linearGradient(
                        colors = listOf(
                            colors.goldHighlightBg.copy(alpha = 0.72f),
                            colors.parchmentCard
                        )
                    )
                )
                .padding(14.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .size(8.dp)
                            .clip(CircleShape)
                            .background(statusFg)
                    )
                    Text(
                        text = "${stringResource(R.string.current_slot_label)} • ${todaySchedule.dayName}",
                        style = MaterialTheme.typography.labelMedium.copy(
                            fontWeight = FontWeight.Bold,
                            color = colors.royalMaroon
                        )
                    )
                }

                if (!isViewingToday) {
                    Surface(
                        shape = RoundedCornerShape(50),
                        color = colors.royalMaroon,
                        modifier = Modifier
                            .minimumInteractiveComponentSize()
                            .heightIn(min = 36.dp)
                            .clip(RoundedCornerShape(50))
                            .clickable(role = Role.Button, onClick = onJumpToTodayNow)
                            .testTag("spotlight_jump_today")
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Outlined.MyLocation,
                                contentDescription = null,
                                tint = colors.paleGold,
                                modifier = Modifier.size(13.dp)
                            )
                            Text(
                                text = stringResource(R.string.badge_today),
                                style = MaterialTheme.typography.labelSmall.copy(
                                    color = colors.warmOnMaroon,
                                    fontWeight = FontWeight.Bold
                                )
                            )
                        }
                    }
                } else {
                    Surface(
                        shape = RoundedCornerShape(50),
                        color = colors.royalMaroon.copy(alpha = 0.1f),
                        border = BorderStroke(0.8.dp, colors.templeGold.copy(alpha = 0.6f))
                    ) {
                        Text(
                            text = if (isDaytimeCycle) {
                                stringResource(R.string.day_period_am)
                            } else {
                                stringResource(R.string.day_period_pm)
                            },
                            style = MaterialTheme.typography.labelSmall.copy(
                                color = colors.royalMaroon,
                                fontWeight = FontWeight.SemiBold
                            ),
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(10.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                // Status Badge Circle
                Surface(
                    shape = RoundedCornerShape(14.dp),
                    color = statusBg,
                    border = BorderStroke(1.5.dp, statusBorder),
                    modifier = Modifier.size(56.dp)
                ) {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center
                    ) {
                        Text(
                            text = activeSlot.status.symbol,
                            fontSize = 24.sp,
                            fontWeight = FontWeight.Bold,
                            color = statusFg,
                            lineHeight = 26.sp
                        )
                    }
                }

                Column(
                    modifier = Modifier.weight(1f),
                    verticalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Text(
                            text = activeSlot.timeLabel,
                            style = MaterialTheme.typography.titleMedium.copy(
                                fontWeight = FontWeight.Bold,
                                color = colors.maroonInk
                            )
                        )
                        Surface(
                            shape = RoundedCornerShape(50),
                            color = statusBg,
                            border = BorderStroke(0.8.dp, statusBorder)
                        ) {
                            Text(
                                text = stringResource(activeSlot.status.labelRes),
                                style = MaterialTheme.typography.labelSmall.copy(
                                    color = statusFg,
                                    fontWeight = FontWeight.Bold
                                ),
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp),
                                maxLines = 1
                            )
                        }
                    }

                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        InfoPill(
                            label = stringResource(R.string.col_gowri),
                            value = activeSlot.gowri,
                            containerColor = colors.silkCreamBg,
                            borderColor = colors.goldBorder,
                            valueColor = colors.royalMaroon
                        )
                        InfoPill(
                            label = stringResource(R.string.col_hora),
                            value = activeSlot.hora,
                            containerColor = colors.silkCreamBg,
                            borderColor = colors.goldBorder,
                            valueColor = colors.maroonInk
                        )
                        if (activeSlot.specialPeriod != InauspiciousPeriod.NONE) {
                            Surface(
                                shape = RoundedCornerShape(8.dp),
                                color = if (activeSlot.specialPeriod == InauspiciousPeriod.RAHU) {
                                    colors.alertRahuBg
                                } else {
                                    colors.alertYemaBg
                                }
                            ) {
                                Row(
                                    modifier = Modifier.padding(horizontal = 7.dp, vertical = 3.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(3.dp)
                                ) {
                                    Icon(
                                        imageVector = Icons.Outlined.WarningAmber,
                                        contentDescription = null,
                                        tint = Color.White,
                                        modifier = Modifier.size(12.dp)
                                    )
                                    Text(
                                        text = activeSlot.specialPeriod.label,
                                        style = MaterialTheme.typography.labelSmall.copy(
                                            color = Color.White,
                                            fontWeight = FontWeight.Bold
                                        )
                                    )
                                }
                            }
                        }
                    }
                }
            }

            if (gowriInfo != null || horaInfo != null) {
                Spacer(modifier = Modifier.height(10.dp))
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(1.dp)
                        .background(colors.goldBorder.copy(alpha = 0.55f))
                )
                Spacer(modifier = Modifier.height(8.dp))
                if (gowriInfo != null) {
                    Text(
                        text = "• ${gowriInfo.fullName}: ${gowriInfo.meaning}",
                        style = MaterialTheme.typography.bodySmall.copy(
                            color = colors.maroonInk.copy(alpha = 0.88f)
                        ),
                        maxLines = 2,
                        overflow = TextOverflow.Ellipsis
                    )
                }
                if (horaInfo != null) {
                    Spacer(modifier = Modifier.height(2.dp))
                    Text(
                        text = "• ${horaInfo.fullName} ஓரை: ${horaInfo.meaning}",
                        style = MaterialTheme.typography.bodySmall.copy(
                            color = colors.maroonMuted
                        ),
                        maxLines = 2,
                        overflow = TextOverflow.Ellipsis
                    )
                }
            }
        }
    }
}

@Composable
private fun InfoPill(
    label: String,
    value: String,
    containerColor: Color,
    borderColor: Color,
    valueColor: Color
) {
    val colors = PanchangamTheme.colors
    Surface(
        shape = RoundedCornerShape(8.dp),
        color = containerColor,
        border = BorderStroke(0.8.dp, borderColor)
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 7.dp, vertical = 3.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "$label: ",
                style = MaterialTheme.typography.labelSmall.copy(
                    color = colors.subtleBrown,
                    fontSize = 10.sp
                )
            )
            Text(
                text = value,
                style = MaterialTheme.typography.labelSmall.copy(
                    color = valueColor,
                    fontWeight = FontWeight.Bold,
                    fontSize = 11.sp
                )
            )
        }
    }
}
