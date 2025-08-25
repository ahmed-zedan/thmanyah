package com.thmanyah.features.dashboard.presentation.component.section

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.runtime.key
import androidx.compose.ui.Modifier
import androidx.compose.ui.input.nestedscroll.nestedScroll
import androidx.compose.ui.platform.rememberNestedScrollInteropConnection
import com.thmanyah.features.dashboard.domain.entities.SectionEntity
import com.thmanyah.features.dashboard.presentation.component.content.ContentRenderer
import com.thmanyah.ui.theme.Dimens

@Composable
fun SquareSection(section: SectionEntity) {
    LazyRow(
        horizontalArrangement = Arrangement.spacedBy(Dimens.spacing3S),
        modifier = Modifier
            .fillMaxWidth()
            .nestedScroll(rememberNestedScrollInteropConnection())
    ) {
        items(section.contents) { content ->
            key(content) {
                val renderer = ContentRenderer.create(content)
                renderer.RenderSquare(
                    content = content,
                    modifier = Modifier.fillParentMaxWidth(0.4f)
                )
            }
        }
    }
}
