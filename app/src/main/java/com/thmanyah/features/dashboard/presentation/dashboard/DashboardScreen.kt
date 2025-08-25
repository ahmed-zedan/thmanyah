package com.thmanyah.features.dashboard.presentation.dashboard

import androidx.compose.foundation.gestures.snapping.SnapLayoutInfoProvider
import androidx.compose.foundation.gestures.snapping.rememberSnapFlingBehavior
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.key
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.paging.compose.collectAsLazyPagingItems
import com.thmanyah.features.dashboard.domain.entities.SectionEntity
import com.thmanyah.features.dashboard.domain.entities.SectionType
import com.thmanyah.features.dashboard.presentation.component.section.BigSquareSection
import com.thmanyah.features.dashboard.presentation.component.section.QueueSection
import com.thmanyah.features.dashboard.presentation.component.section.SectionItem
import com.thmanyah.features.dashboard.presentation.component.section.SquareSection
import com.thmanyah.features.dashboard.presentation.component.section.TwoLinesGridSection
import com.thmanyah.ui.components.LazyPagingColumn
import com.thmanyah.ui.theme.Dimens
import kotlinx.serialization.Serializable

@Serializable
data object DashboardScreenRoute

@Composable
@OptIn(ExperimentalMaterial3Api::class)
fun DashboardScreen(
    onSearch: () -> Unit,
    viewModel: DashboardViewModel = hiltViewModel()
) {
    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = {
                    Text(text = "Dashboard")
                },
                actions = {
                    IconButton(onClick = onSearch) {
                        Icon(
                            imageVector = Icons.Default.Search,
                            contentDescription = "Search"
                        )
                    }
                }
            )
        },
        modifier = Modifier.fillMaxSize(),
    ) { innerPadding ->
        val sections = viewModel.sections.collectAsLazyPagingItems()
        val state = rememberLazyListState()

        // If you'd like to customize either the snap behavior or the layout provider
        val snappingLayout = remember(state) { SnapLayoutInfoProvider(state) }
        val flingBehavior = rememberSnapFlingBehavior(snappingLayout)

        LazyPagingColumn(
            pagingItems = sections,
            onRetry = { sections.retry() },
            contentType = { index -> sections[index]?.type },
            contentPadding = PaddingValues(Dimens.spacing2M),
            state = state,
            flingBehavior = flingBehavior,
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) { section ->
            key(section) {
                SectionItem(
                    section = section,
                    modifier = Modifier.fillMaxWidth()
                )
            }
        }
    }
}


