package com.example.ui.components

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.spring
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.selected
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.data.DaySchedule
import com.example.ui.theme.PanchangamTheme

@Composable
fun DayPagerTabs(
    days: List<DaySchedule>,
    selectedDayIndex: Int,
    todayDayIndex: Int,
    onSelectDay: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    val colors = PanchangamTheme.colors
    val rowState = rememberLazyListState()

    LaunchedEffect(selectedDayIndex) {
        rowState.animateScrollToItem(
            index = (selectedDayIndex - 1).coerceAtLeast(0)
        )
    }

    Surface(
        color = colors.parchmentCard,
        tonalElevation = 1.dp,
        modifier = modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.fillMaxWidth()) {
            LazyRow(
                state = rowState,
                contentPadding = PaddingValues(horizontal = 12.dp, vertical = 10.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                itemsIndexed(days, key = { _, d -> d.dayIndex }) { index, day ->
                    val isSelected = index == selectedDayIndex
                    val isToday = index == todayDayIndex

                    val bgColor by animateColorAsState(
                        targetValue = if (isSelected) colors.royalMaroon else colors.silkCreamBg,
                        animationSpec = spring(stiffness = Spring.StiffnessMediumLow),
                        label = "day_tab_bg"
                    )
                    val borderColor by animateColorAsState(
                        targetValue = when {
                            isSelected -> colors.brightGold
                            isToday -> colors.templeGold
                            else -> colors.creamDivider
                        },
                        animationSpec = spring(stiffness = Spring.StiffnessMediumLow),
                        label = "day_tab_border"
                    )
                    val titleColor by animateColorAsState(
                        targetValue = if (isSelected) colors.warmOnMaroon else colors.maroonInk,
                        label = "day_tab_title"
                    )
                    val soolamColor by animateColorAsState(
                        targetValue = if (isSelected) colors.paleGold else colors.maroonMuted,
                        label = "day_tab_soolam"
                    )

                    Surface(
                        shape = RoundedCornerShape(14.dp),
                        color = bgColor,
                        border = BorderStroke(
                            width = if (isSelected || isToday) 1.5.dp else 1.dp,
                            color = borderColor
                        ),
                        modifier = Modifier
                            .heightIn(min = 52.dp)
                            .clip(RoundedCornerShape(14.dp))
                            .semantics { selected = isSelected }
                            .clickable(role = Role.Tab) { onSelectDay(index) }
                            .testTag("day_tab_${day.dayIndex}")
                    ) {
                        Column(
                            modifier = Modifier.padding(horizontal = 14.dp, vertical = 8.dp),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.Center
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.Center
                            ) {
                                if (isToday) {
                                    Box(
                                        modifier = Modifier
                                            .size(6.dp)
                                            .clip(CircleShape)
                                            .background(
                                                if (isSelected) colors.brightGold else colors.statusGood
                                            )
                                    )
                                    Spacer(modifier = Modifier.width(5.dp))
                                }
                                Text(
                                    text = day.dayName,
                                    style = MaterialTheme.typography.titleSmall.copy(
                                        fontWeight = if (isSelected) FontWeight.Bold else FontWeight.SemiBold,
                                        color = titleColor
                                    ),
                                    maxLines = 1
                                )
                            }
                            Spacer(modifier = Modifier.height(1.dp))
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.Center
                            ) {
                                Text(
                                    text = "(${day.soolam})",
                                    style = MaterialTheme.typography.labelSmall.copy(
                                        fontSize = 10.5.sp,
                                        color = soolamColor
                                    ),
                                    maxLines = 1
                                )
                                if (isToday) {
                                    Spacer(modifier = Modifier.width(4.dp))
                                    Text(
                                        text = stringResource(R.string.badge_today),
                                        style = MaterialTheme.typography.labelSmall.copy(
                                            fontSize = 9.5.sp,
                                            fontWeight = FontWeight.Bold,
                                            color = if (isSelected) colors.brightGold else colors.statusGood
                                        ),
                                        maxLines = 1
                                    )
                                }
                            }
                        }
                    }
                }
            }

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(1.dp)
                    .background(colors.creamDivider)
            )
        }
    }
}
