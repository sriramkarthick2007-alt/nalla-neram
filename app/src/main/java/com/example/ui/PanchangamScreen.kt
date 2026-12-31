package com.example.ui

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.animation.scaleOut
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.LocationOn
import androidx.compose.material.icons.outlined.MyLocation
import androidx.compose.material3.ExtendedFloatingActionButton
import androidx.compose.material3.FloatingActionButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.R
import com.example.data.PanchangamStatus
import com.example.data.SlotFilter
import com.example.ui.components.CurrentSlotSpotlight
import com.example.ui.components.DayPagerTabs
import com.example.ui.components.DayScheduleHeader
import com.example.ui.components.EmptyFilteredState
import com.example.ui.components.FilterAndLegendBar
import com.example.ui.components.HeaderBanner
import com.example.ui.components.MeaningGuideSheet
import com.example.ui.components.TimeSlotRow
import com.example.ui.theme.PanchangamTheme
import kotlinx.coroutines.launch

@Composable
fun PanchangamScreen(
    viewModel: PanchangamViewModel
) {
    val state by viewModel.uiState.collectAsStateWithLifecycle()
    val colors = PanchangamTheme.colors
    val coroutineScope = rememberCoroutineScope()

    val pagerState = rememberPagerState(
        initialPage = state.todayDayIndex,
        pageCount = { state.days.size }
    )

    // Keep ViewModel selectedDayIndex synced with swipeable pager
    LaunchedEffect(pagerState.currentPage) {
        if (state.selectedDayIndex != pagerState.currentPage) {
            viewModel.selectDay(pagerState.currentPage)
        }
    }

    val todayListState = rememberLazyListState()

    val showJumpToNow by remember {
        derivedStateOf {
            pagerState.currentPage != state.todayDayIndex
        }
    }

    val jumpCd = stringResource(R.string.cd_jump_now)

    Scaffold(
        containerColor = colors.silkCreamBg,
        contentWindowInsets = WindowInsets(0, 0, 0, 0),
        floatingActionButton = {
            AnimatedVisibility(
                visible = showJumpToNow,
                enter = fadeIn() + scaleIn(),
                exit = fadeOut() + scaleOut()
            ) {
                ExtendedFloatingActionButton(
                    onClick = {
                        coroutineScope.launch {
                            pagerState.animateScrollToPage(state.todayDayIndex)
                            viewModel.selectDay(state.todayDayIndex)
                            viewModel.selectFilter(SlotFilter.ALL)
                        }
                    },
                    containerColor = colors.royalMaroon,
                    contentColor = colors.paleGold,
                    elevation = FloatingActionButtonDefaults.elevation(defaultElevation = 4.dp),
                    modifier = Modifier
                        .navigationBarsPadding()
                        .semantics { contentDescription = jumpCd }
                        .testTag("jump_to_today_fab"),
                    icon = {
                        Icon(
                            imageVector = Icons.Outlined.MyLocation,
                            contentDescription = null,
                            modifier = Modifier.size(18.dp)
                        )
                    },
                    text = {
                        Text(
                            text = stringResource(R.string.jump_to_now),
                            style = MaterialTheme.typography.labelLarge.copy(
                                fontWeight = FontWeight.Bold,
                                color = colors.paleGold
                            )
                        )
                    }
                )
            }
        }
    ) { innerPadding ->
        BoxWithConstraints(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .background(colors.silkCreamBg)
        ) {
            val isWideScreen = maxWidth >= 700.dp
            val contentMaxWidth = if (isWideScreen) 760.dp else maxWidth

            Column(
                modifier = Modifier.fillMaxSize(),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                HeaderBanner(
                    formattedTime = state.formattedTime,
                    onOpenMeaningGuide = viewModel::openMeaningGuide
                )

                DayPagerTabs(
                    days = state.days,
                    selectedDayIndex = pagerState.currentPage,
                    todayDayIndex = state.todayDayIndex,
                    onSelectDay = { target ->
                        coroutineScope.launch {
                            pagerState.animateScrollToPage(target)
                        }
                    }
                )

                HorizontalPager(
                    state = pagerState,
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxWidth()
                        .testTag("day_horizontal_pager")
                ) { pageIndex ->
                    val daySchedule = state.days[pageIndex]
                    val isTodayPage = pageIndex == state.todayDayIndex
                    val listState = if (isTodayPage) todayListState else rememberLazyListState()

                    val filteredSlots = remember(daySchedule, state.selectedFilter) {
                        when (state.selectedFilter) {
                            SlotFilter.ALL -> daySchedule.slots
                            SlotFilter.GOOD_ONLY -> daySchedule.slots.filter {
                                it.status == PanchangamStatus.GOOD
                            }
                            SlotFilter.EXCLUDE_BAD -> daySchedule.slots.filter {
                                it.status != PanchangamStatus.BAD
                            }
                        }
                    }

                    Box(
                        modifier = Modifier.fillMaxSize(),
                        contentAlignment = Alignment.TopCenter
                    ) {
                        LazyColumn(
                            state = listState,
                            contentPadding = PaddingValues(
                                start = 12.dp,
                                end = 12.dp,
                                top = 12.dp,
                                bottom = 28.dp
                            ),
                            modifier = Modifier
                                .widthIn(max = contentMaxWidth)
                                .fillMaxSize()
                                .navigationBarsPadding()
                        ) {
                            // Live Current Slot Spotlight
                            item(key = "spotlight_$pageIndex") {
                                CurrentSlotSpotlight(
                                    todaySchedule = state.todaySchedule,
                                    activeSlot = state.currentActiveSlot,
                                    isDaytimeCycle = state.isDaytimeCycle,
                                    isViewingToday = isTodayPage,
                                    onJumpToTodayNow = {
                                        coroutineScope.launch {
                                            pagerState.animateScrollToPage(state.todayDayIndex)
                                            viewModel.selectFilter(SlotFilter.ALL)
                                            val targetRow = (state.currentSlotIndex + 3)
                                            todayListState.animateScrollToItem(targetRow)
                                        }
                                    }
                                )
                                Spacer(modifier = Modifier.height(12.dp))
                            }

                            // Filter Chips + Exact Status Legend
                            item(key = "filters_$pageIndex") {
                                FilterAndLegendBar(
                                    selectedFilter = state.selectedFilter,
                                    onSelectFilter = viewModel::selectFilter
                                )
                                Spacer(modifier = Modifier.height(14.dp))
                            }

                            // Table Title & Column Headers
                            item(key = "header_$pageIndex") {
                                DayScheduleHeader(
                                    daySchedule = daySchedule,
                                    isToday = isTodayPage,
                                    visibleCount = filteredSlots.size
                                )
                            }

                            if (filteredSlots.isEmpty()) {
                                item(key = "empty_$pageIndex") {
                                    EmptyFilteredState()
                                }
                            } else {
                                itemsIndexed(
                                    items = filteredSlots,
                                    key = { _, slot -> "d${pageIndex}_s${slot.slotIndex}" }
                                ) { rowIdx, slot ->
                                    val isCurrentActive = isTodayPage && slot.slotIndex == state.currentSlotIndex
                                    val expandedKey = "${pageIndex}_${slot.slotIndex}"
                                    val isExpanded = state.expandedSlotKey == expandedKey
                                    val isLastRow = rowIdx == filteredSlots.lastIndex

                                    TimeSlotRow(
                                        slot = slot,
                                        dayIndex = pageIndex,
                                        isEvenRow = rowIdx % 2 == 0,
                                        isCurrentActive = isCurrentActive,
                                        isExpanded = isExpanded,
                                        isLastRow = isLastRow,
                                        onToggleExpand = {
                                            viewModel.toggleExpandedSlot(pageIndex, slot.slotIndex)
                                        }
                                    )
                                }
                            }

                            // Traditional Cycle Info & Brand Address Footer
                            item(key = "footer_$pageIndex") {
                                Spacer(modifier = Modifier.height(18.dp))
                                BrandFooterCard()
                                Spacer(modifier = Modifier.height(12.dp))
                            }
                        }
                    }
                }
            }
        }
    }

    if (state.isMeaningGuideOpen) {
        MeaningGuideSheet(onDismiss = viewModel::closeMeaningGuide)
    }
}

@Composable
private fun BrandFooterCard() {
    val colors = PanchangamTheme.colors
    Surface(
        shape = RoundedCornerShape(16.dp),
        color = colors.royalMaroon,
        border = BorderStroke(1.dp, colors.templeGold.copy(alpha = 0.65f)),
        modifier = Modifier
            .fillMaxWidth()
            .testTag("brand_footer")
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(
                    Brush.verticalGradient(
                        colors = listOf(colors.royalMaroon, colors.deepMaroon)
                    )
                )
                .padding(horizontal = 16.dp, vertical = 14.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(5.dp)
        ) {
            Text(
                text = stringResource(R.string.brand_title),
                style = MaterialTheme.typography.titleSmall.copy(
                    color = colors.paleGold,
                    fontWeight = FontWeight.Bold
                ),
                textAlign = TextAlign.Center
            )
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Center
            ) {
                Icon(
                    imageVector = Icons.Outlined.LocationOn,
                    contentDescription = null,
                    tint = colors.brightGold,
                    modifier = Modifier.size(14.dp)
                )
                Spacer(modifier = Modifier.size(4.dp))
                Text(
                    text = stringResource(R.string.brand_footer),
                    style = MaterialTheme.typography.bodySmall.copy(
                        color = colors.warmOnMaroon.copy(alpha = 0.92f)
                    ),
                    textAlign = TextAlign.Center
                )
            }
            Text(
                text = stringResource(R.string.day_slot_hint),
                style = MaterialTheme.typography.labelSmall.copy(
                    color = colors.paleGold.copy(alpha = 0.72f)
                ),
                textAlign = TextAlign.Center
            )
        }
    }
}
