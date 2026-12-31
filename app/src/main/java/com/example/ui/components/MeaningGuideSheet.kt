package com.example.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Close
import androidx.compose.material.icons.outlined.Schedule
import androidx.compose.material.icons.outlined.Stars
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.data.MeaningEntry
import com.example.data.PanchangamData
import com.example.data.PanchangamStatus
import com.example.ui.theme.PanchangamTheme

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MeaningGuideSheet(
    onDismiss: () -> Unit
) {
    val colors = PanchangamTheme.colors
    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)

    ModalBottomSheet(
        onDismissRequest = onDismiss,
        sheetState = sheetState,
        containerColor = colors.silkCreamBg,
        contentColor = colors.maroonInk,
        dragHandle = {
            Box(
                modifier = Modifier
                    .padding(vertical = 10.dp)
                    .width(42.dp)
                    .height(4.dp)
                    .clip(RoundedCornerShape(50))
                    .background(colors.templeGold.copy(alpha = 0.7f))
            )
        }
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .navigationBarsPadding()
        ) {
            // Sheet Header
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp, vertical = 4.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = stringResource(R.string.meaning_guide_title),
                        style = MaterialTheme.typography.titleLarge.copy(
                            color = colors.royalMaroon
                        )
                    )
                    Text(
                        text = stringResource(R.string.meaning_guide_subtitle),
                        style = MaterialTheme.typography.bodySmall.copy(
                            color = colors.subtleBrown
                        )
                    )
                }

                IconButton(
                    onClick = onDismiss,
                    modifier = Modifier.testTag("close_meaning_guide_button")
                ) {
                    Icon(
                        imageVector = Icons.Outlined.Close,
                        contentDescription = stringResource(R.string.cd_close_guide),
                        tint = colors.royalMaroon,
                        modifier = Modifier.size(24.dp)
                    )
                }
            }

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp, vertical = 8.dp)
                    .height(1.dp)
                    .background(colors.goldBorder)
            )

            LazyColumn(
                contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 6.dp, bottom = 28.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                // Status Legend Section
                item {
                    SectionTitle(
                        title = stringResource(R.string.status_legend_title),
                        tint = colors.royalMaroon
                    )
                    Spacer(modifier = Modifier.height(6.dp))
                    Surface(
                        shape = RoundedCornerShape(14.dp),
                        color = colors.parchmentCard,
                        border = BorderStroke(1.dp, colors.goldBorder),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(
                            modifier = Modifier.padding(12.dp),
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            PanchangamStatus.entries.forEach { status ->
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                                ) {
                                    Surface(
                                        shape = RoundedCornerShape(8.dp),
                                        color = colors.statusBackground(status),
                                        border = BorderStroke(1.dp, colors.statusBorder(status)),
                                        modifier = Modifier.size(28.dp)
                                    ) {
                                        Box(contentAlignment = Alignment.Center) {
                                            Text(
                                                text = status.symbol,
                                                fontWeight = FontWeight.Bold,
                                                fontSize = 14.sp,
                                                color = colors.statusForeground(status)
                                            )
                                        }
                                    }
                                    Text(
                                        text = stringResource(status.labelRes),
                                        style = MaterialTheme.typography.bodyMedium.copy(
                                            fontWeight = FontWeight.SemiBold,
                                            color = colors.maroonInk
                                        )
                                    )
                                }
                            }
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(8.dp),
                                modifier = Modifier.padding(top = 2.dp)
                            ) {
                                Surface(
                                    shape = RoundedCornerShape(50),
                                    color = colors.alertRahuBg
                                ) {
                                    Text(
                                        text = stringResource(R.string.rahu_label),
                                        style = MaterialTheme.typography.labelSmall.copy(
                                            color = Color.White,
                                            fontWeight = FontWeight.Bold
                                        ),
                                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp)
                                    )
                                }
                                Surface(
                                    shape = RoundedCornerShape(50),
                                    color = colors.alertYemaBg
                                ) {
                                    Text(
                                        text = stringResource(R.string.yema_label),
                                        style = MaterialTheme.typography.labelSmall.copy(
                                            color = Color.White,
                                            fontWeight = FontWeight.Bold
                                        ),
                                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp)
                                    )
                                }
                                Text(
                                    text = "தவிர்க்க வேண்டிய காலங்கள்",
                                    style = MaterialTheme.typography.bodySmall.copy(
                                        color = colors.statusBad,
                                        fontWeight = FontWeight.Medium
                                    )
                                )
                            }
                        }
                    }
                }

                // Gowri (8 Types)
                item {
                    Spacer(modifier = Modifier.height(6.dp))
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Outlined.Schedule,
                            contentDescription = null,
                            tint = colors.royalMaroon,
                            modifier = Modifier.size(18.dp)
                        )
                        SectionTitle(
                            title = stringResource(R.string.gowri_section_title),
                            tint = colors.royalMaroon
                        )
                    }
                }
                items(PanchangamData.gowriMeanings, key = { "gowri_${it.shortForm}" }) { entry ->
                    MeaningCard(entry = entry)
                }

                // Hora (7 Planets)
                item {
                    Spacer(modifier = Modifier.height(6.dp))
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Outlined.Stars,
                            contentDescription = null,
                            tint = colors.templeGold,
                            modifier = Modifier.size(18.dp)
                        )
                        SectionTitle(
                            title = stringResource(R.string.hora_section_title),
                            tint = colors.royalMaroon
                        )
                    }
                }
                items(PanchangamData.horaMeanings, key = { "hora_${it.shortForm}" }) { entry ->
                    MeaningCard(entry = entry)
                }
            }
        }
    }
}

@Composable
private fun SectionTitle(
    title: String,
    tint: Color
) {
    Text(
        text = title,
        style = MaterialTheme.typography.titleMedium.copy(
            fontWeight = FontWeight.Bold,
            color = tint
        )
    )
}

@Composable
private fun MeaningCard(
    entry: MeaningEntry
) {
    val colors = PanchangamTheme.colors
    val dotColor = when (entry.tone) {
        PanchangamStatus.GOOD -> colors.statusGood
        PanchangamStatus.BAD -> colors.statusBad
        PanchangamStatus.AVERAGE -> colors.statusAverage
        PanchangamStatus.FAIR -> colors.statusFair
        null -> colors.templeGold
    }

    val badgeLabel = if (entry.shortForm == entry.fullName) {
        entry.shortForm
    } else {
        "${entry.shortForm} (${entry.fullName})"
    }

    Surface(
        shape = RoundedCornerShape(14.dp),
        color = colors.parchmentCard,
        border = BorderStroke(1.dp, colors.creamDivider),
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 14.dp, vertical = 12.dp),
            verticalAlignment = Alignment.Top,
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Box(
                modifier = Modifier
                    .padding(top = 6.dp)
                    .size(9.dp)
                    .clip(CircleShape)
                    .background(dotColor)
            )
            Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                Text(
                    text = badgeLabel,
                    style = MaterialTheme.typography.titleSmall.copy(
                        fontWeight = FontWeight.Bold,
                        color = colors.royalMaroon
                    )
                )
                Text(
                    text = entry.meaning,
                    style = MaterialTheme.typography.bodyMedium.copy(
                        color = colors.maroonInk.copy(alpha = 0.9f)
                    )
                )
            }
        }
    }
}
