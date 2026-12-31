package com.example.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.selected
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.PanchangamStatus
import com.example.data.SlotFilter
import com.example.ui.theme.PanchangamTheme

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun FilterAndLegendBar(
    selectedFilter: SlotFilter,
    onSelectFilter: (SlotFilter) -> Unit,
    modifier: Modifier = Modifier
) {
    val colors = PanchangamTheme.colors

    Column(
        modifier = modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        // Filter Chips Row (scrollable for narrow Tamil labels, min 48.dp touch target)
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .horizontalScroll(rememberScrollState()),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            SlotFilter.entries.forEach { filter ->
                val isSelected = filter == selectedFilter
                val bgColor = when {
                    isSelected && filter == SlotFilter.GOOD_ONLY -> colors.statusGood
                    isSelected -> colors.royalMaroon
                    else -> colors.parchmentCard
                }
                val borderColor = when {
                    isSelected && filter == SlotFilter.GOOD_ONLY -> colors.statusGood
                    isSelected -> colors.brightGold
                    else -> colors.goldBorder
                }
                val textColor = if (isSelected) colors.warmOnMaroon else colors.maroonInk

                Surface(
                    shape = RoundedCornerShape(50),
                    color = bgColor,
                    border = BorderStroke(if (isSelected) 1.5.dp else 1.dp, borderColor),
                    modifier = Modifier
                        .heightIn(min = 48.dp)
                        .clip(RoundedCornerShape(50))
                        .semantics { selected = isSelected }
                        .clickable(role = Role.RadioButton) { onSelectFilter(filter) }
                        .testTag("filter_chip_${filter.name.lowercase()}")
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 14.dp, vertical = 10.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = stringResource(filter.labelRes),
                            style = MaterialTheme.typography.labelLarge.copy(
                                fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium,
                                color = textColor
                            ),
                            maxLines = 1
                        )
                    }
                }
            }
        }

        // Exact 4-Status Legend Strip
        Surface(
            shape = RoundedCornerShape(12.dp),
            color = colors.parchmentCard,
            border = BorderStroke(1.dp, colors.creamDivider),
            modifier = Modifier.fillMaxWidth()
        ) {
            FlowRow(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 10.dp, vertical = 8.dp),
                horizontalArrangement = Arrangement.spacedBy(10.dp),
                verticalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                PanchangamStatus.entries.forEach { status ->
                    Row(
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Surface(
                            shape = RoundedCornerShape(6.dp),
                            color = colors.statusBackground(status),
                            border = BorderStroke(0.8.dp, colors.statusBorder(status))
                        ) {
                            Text(
                                text = status.symbol,
                                fontSize = 11.sp,
                                fontWeight = FontWeight.Bold,
                                color = colors.statusForeground(status),
                                modifier = Modifier.padding(horizontal = 5.dp, vertical = 1.dp)
                            )
                        }
                        Spacer(modifier = Modifier.width(5.dp))
                        Text(
                            text = stringResource(status.labelRes),
                            style = MaterialTheme.typography.labelSmall.copy(
                                color = colors.maroonInk,
                                fontWeight = FontWeight.Medium
                            ),
                            maxLines = 1
                        )
                    }
                }
            }
        }
    }
}
