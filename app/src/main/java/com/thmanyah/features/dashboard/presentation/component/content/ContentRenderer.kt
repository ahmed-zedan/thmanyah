package com.thmanyah.features.dashboard.presentation.component.content

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import com.thmanyah.features.dashboard.domain.entities.AudioArticleEntity
import com.thmanyah.features.dashboard.domain.entities.AudioBookEntity
import com.thmanyah.features.dashboard.domain.entities.ContentEntity
import com.thmanyah.features.dashboard.domain.entities.EpisodeEntity
import com.thmanyah.features.dashboard.domain.entities.PodcastEntity

interface ContentRenderer {
    @Composable
    fun RenderSquare(content: ContentEntity, modifier: Modifier)

    @Composable
    fun RenderTwoLines(content: ContentEntity, modifier: Modifier)

    @Composable
    fun RenderBigSquare(content: ContentEntity, modifier: Modifier)

    @Composable
    fun RenderQueue(content: ContentEntity, modifier: Modifier)

    companion object {
        @Composable
        fun create(content: ContentEntity): ContentRenderer {
            return when (content) {
                is PodcastEntity -> remember { PodcastRenderer() }
                is EpisodeEntity -> remember { EpisodeRenderer() }
                is AudioBookEntity -> remember { AudioBookRenderer() }
                is AudioArticleEntity -> remember { AudioArticleRenderer() }
            }
        }
    }
}
