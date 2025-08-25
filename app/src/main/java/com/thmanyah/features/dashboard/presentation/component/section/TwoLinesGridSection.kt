package com.thmanyah.features.dashboard.presentation.component.section

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.grid.LazyHorizontalGrid
import androidx.compose.runtime.Composable
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.input.nestedscroll.nestedScroll
import androidx.compose.ui.platform.rememberNestedScrollInteropConnection
import com.thmanyah.features.dashboard.domain.entities.ContentEntity
import com.thmanyah.features.dashboard.domain.entities.SectionEntity
import com.thmanyah.features.dashboard.presentation.component.content.ContentRenderer
import com.thmanyah.ui.theme.Dimens

@Composable
fun TwoLinesGridSection(section: SectionEntity) {
    LazyRow(
        horizontalArrangement = Arrangement.spacedBy(Dimens.spacing3S),
        modifier = Modifier
            .fillMaxWidth()
            .nestedScroll(rememberNestedScrollInteropConnection()),
    ) {
        items((section.contents.size + 1) / 2, key = { index -> index }) { columnIndex ->
            Column(
                verticalArrangement = Arrangement.spacedBy(Dimens.spacing3S),
                modifier = Modifier.fillParentMaxWidth(0.85f) // Set your desired column width
            ) {
                // First row item (even indices)
                val firstIndex = columnIndex * 2
                if (firstIndex < section.contents.size) {
                    val content = section.contents[firstIndex]
                    val renderer = ContentRenderer.create(content)
                    renderer.RenderTwoLines(content, Modifier.fillMaxWidth())
                }

                // Second row item (odd indices)
                val secondIndex = columnIndex * 2 + 1
                if (secondIndex < section.contents.size) {
                    val content = section.contents[secondIndex]
                    val renderer = ContentRenderer.create(content)
                    renderer.RenderTwoLines(content, Modifier.fillMaxWidth())
                }
            }
        }
    }
}
