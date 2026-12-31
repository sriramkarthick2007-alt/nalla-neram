package com.example.ui.components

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
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.AutoStories
import androidx.compose.material.icons.outlined.Schedule
import androidx.compose.material.icons.outlined.WbSunny
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalInspectionMode
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.example.R
import com.example.ui.theme.PanchangamTheme

@Composable
fun HeaderBanner(
    formattedTime: String,
    onOpenMeaningGuide: () -> Unit,
    modifier: Modifier = Modifier
) {
    val colors = PanchangamTheme.colors
    val headerBgPreview = if (LocalInspectionMode.current) {
        painterResource(R.drawable.img_header_motif_1798722138056)
    } else null
    val emblemPreview = if (LocalInspectionMode.current) {
        painterResource(R.drawable.ic_panchangam_art_1798722137273)
    } else null
    val guideCd = stringResource(R.string.cd_meaning_guide)

    Box(
        modifier = modifier
            .fillMaxWidth()
            .background(
                Brush.verticalGradient(
                    colors = listOf(colors.deepMaroon, colors.royalMaroon)
                )
            )
    ) {
        // Subtle traditional silk kolam filigree background
        AsyncImage(
            model = R.drawable.img_header_motif_1798722138056,
            contentDescription = stringResource(R.string.cd_header_bg),
            placeholder = headerBgPreview,
            error = headerBgPreview,
            contentScale = ContentScale.Crop,
            alpha = 0.55f,
            modifier = Modifier.matchParentSize()
        )

        // Atmospheric readability scrim
        Box(
            modifier = Modifier
                .matchParentSize()
                .background(
                    Brush.verticalGradient(
                        colors = listOf(
                            colors.deepMaroon.copy(alpha = 0.48f),
                            colors.royalMaroon.copy(alpha = 0.68f),
                            colors.deepMaroon.copy(alpha = 0.88f)
                        )
                    )
                )
        )

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .statusBarsPadding()
                .padding(horizontal = 16.dp, vertical = 12.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Top Utility Bar: Live Time Pill + Meaning Guide Button
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Surface(
                    shape = RoundedCornerShape(50),
                    color = colors.deepMaroon.copy(alpha = 0.72f),
                    border = BorderStroke(1.dp, colors.templeGold.copy(alpha = 0.48f))
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(5.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Outlined.Schedule,
                            contentDescription = null,
                            tint = colors.brightGold,
                            modifier = Modifier.size(14.dp)
                        )
                        Text(
                            text = formattedTime,
                            style = MaterialTheme.typography.labelMedium.copy(
                                fontWeight = FontWeight.SemiBold,
                                color = colors.paleGold
                            ),
                            maxLines = 1
                        )
                        Box(
                            modifier = Modifier
                                .size(4.dp)
                                .clip(CircleShape)
                                .background(colors.templeGold.copy(alpha = 0.7f))
                        )
                        Text(
                            text = stringResource(R.string.offline_ready_badge),
                            style = MaterialTheme.typography.labelSmall.copy(
                                color = colors.warmOnMaroon.copy(alpha = 0.85f)
                            ),
                            maxLines = 1
                        )
                    }
                }

                // Meaning Guide Button (min 48.dp touch target)
                Surface(
                    shape = RoundedCornerShape(50),
                    color = colors.templeGold.copy(alpha = 0.18f),
                    border = BorderStroke(1.dp, colors.brightGold),
                    modifier = Modifier
                        .heightIn(min = 48.dp)
                        .clip(RoundedCornerShape(50))
                        .semantics { contentDescription = guideCd }
                        .clickable(role = Role.Button, onClick = onOpenMeaningGuide)
                        .testTag("meaning_guide_button")
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Outlined.AutoStories,
                            contentDescription = null,
                            tint = colors.paleGold,
                            modifier = Modifier.size(16.dp)
                        )
                        Text(
                            text = stringResource(R.string.meaning_guide_button),
                            style = MaterialTheme.typography.labelMedium.copy(
                                fontWeight = FontWeight.Bold,
                                color = colors.paleGold
                            ),
                            maxLines = 1
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            // Brand Crest Row
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Center,
                modifier = Modifier.fillMaxWidth()
            ) {
                Box(
                    modifier = Modifier
                        .size(48.dp)
                        .clip(CircleShape)
                        .border(1.5.dp, colors.brightGold.copy(alpha = 0.85f), CircleShape)
                        .background(colors.deepMaroon)
                        .padding(2.dp),
                    contentAlignment = Alignment.Center
                ) {
                    AsyncImage(
                        model = R.drawable.ic_panchangam_art_1798722137273,
                        contentDescription = stringResource(R.string.cd_brand_emblem),
                        placeholder = emblemPreview,
                        error = emblemPreview,
                        contentScale = ContentScale.Crop,
                        modifier = Modifier
                            .size(44.dp)
                            .clip(CircleShape)
                    )
                }

                Spacer(modifier = Modifier.width(12.dp))

                Column(
                    modifier = Modifier.weight(1f, fill = false),
                    horizontalAlignment = Alignment.Start
                ) {
                    Text(
                        text = stringResource(R.string.brand_title),
                        style = MaterialTheme.typography.titleLarge.copy(
                            fontSize = 15.5.sp,
                            lineHeight = 22.sp,
                            color = colors.paleGold
                        ),
                        maxLines = 2,
                        overflow = TextOverflow.Ellipsis
                    )
                    Text(
                        text = stringResource(R.string.brand_subtitle),
                        style = MaterialTheme.typography.bodyMedium.copy(
                            fontWeight = FontWeight.SemiBold,
                            color = colors.warmOnMaroon
                        ),
                        maxLines = 2,
                        overflow = TextOverflow.Ellipsis
                    )
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            // Sunrise Calculation Note
            Surface(
                shape = RoundedCornerShape(8.dp),
                color = colors.deepMaroon.copy(alpha = 0.62f),
                border = BorderStroke(0.8.dp, colors.templeGold.copy(alpha = 0.35f))
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.Center
                ) {
                    Icon(
                        imageVector = Icons.Outlined.WbSunny,
                        contentDescription = null,
                        tint = colors.brightGold,
                        modifier = Modifier.size(14.dp)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = stringResource(R.string.brand_note),
                        style = MaterialTheme.typography.labelSmall.copy(
                            color = colors.paleGold.copy(alpha = 0.95f),
                            fontSize = 11.sp
                        ),
                        textAlign = TextAlign.Center
                    )
                }
            }
        }

        // Temple Gold Bottom Border Line
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(2.5.dp)
                .align(Alignment.BottomCenter)
                .background(
                    Brush.horizontalGradient(
                        colors = listOf(
                            colors.templeGold.copy(alpha = 0.4f),
                            colors.brightGold,
                            colors.paleGold,
                            colors.brightGold,
                            colors.templeGold.copy(alpha = 0.4f)
                        )
                    )
                )
        )
    }
}
