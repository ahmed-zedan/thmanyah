package com.thmanyah.features.dashboard.presentation.component.section

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.thmanyah.features.dashboard.domain.entities.SectionEntity
import com.thmanyah.features.dashboard.domain.entities.SectionType
import com.thmanyah.ui.theme.Dimens

@Composable
fun SectionItem(
    section: SectionEntity,
    modifier: Modifier = Modifier
) {
    Column(modifier = modifier) {
        Text(
            text = section.name,
            style = MaterialTheme.typography.titleLarge
        )

        Spacer(Modifier.height(Dimens.spacingM))

        when (section.type) {
            SectionType.SQUARE -> {
                SquareSection(section)
            }

            SectionType.BIG_SQUARE -> {
                BigSquareSection(section)
            }

            SectionType.TWO_LINES_GRID -> {
                TwoLinesGridSection(section)
            }

            SectionType.QUEUE -> {
                QueueSection(section)
            }
        }
    }
}
