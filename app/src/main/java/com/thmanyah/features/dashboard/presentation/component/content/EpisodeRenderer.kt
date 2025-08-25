package com.thmanyah.features.dashboard.presentation.component.content

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.style.TextOverflow
import com.thmanyah.core.utils.formatDuration
import com.thmanyah.core.utils.formatTimestamp
import com.thmanyah.features.dashboard.domain.entities.ContentEntity
import com.thmanyah.features.dashboard.domain.entities.EpisodeEntity
import com.thmanyah.ui.components.RemoteImage
import com.thmanyah.ui.theme.Dimens

class EpisodeRenderer : ContentRenderer {
    @Composable
    override fun RenderSquare(content: ContentEntity, modifier: Modifier) {
        val episode = content as EpisodeEntity
        EpisodeSquareItem(episode, modifier)
    }

    @Composable
    override fun RenderTwoLines(content: ContentEntity, modifier: Modifier) {
        val episode = content as EpisodeEntity
        EpisodeTwoLinesItem(episode, modifier)
    }

    @Composable
    override fun RenderBigSquare(content: ContentEntity, modifier: Modifier) {
        val episode = content as EpisodeEntity
        EpisodeBigSquareItem(episode, modifier)
    }

    @Composable
    override fun RenderQueue(content: ContentEntity, modifier: Modifier) {
        val episode = content as EpisodeEntity
        EpisodeQueueItem(episode, modifier)
    }
}

@Composable
fun EpisodeSquareItem(episode: EpisodeEntity, modifier: Modifier = Modifier) {
    Column(modifier = modifier) {
        RemoteImage(
            url = episode.avatarUrl,
            contentDescription = episode.name,
            modifier = Modifier
                .fillMaxWidth()
                .aspectRatio(1f)
                .clip(MaterialTheme.shapes.medium),
        )

        Spacer(modifier = Modifier.height(Dimens.spacing2XS))

        Text(
            text = episode.name,
            style = MaterialTheme.typography.bodyMedium,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis
        )

        Text(
            text = formatDuration(episode.duration),
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier
                .background(
                    MaterialTheme.colorScheme.surfaceVariant,
                    MaterialTheme.shapes.small
                )
                .padding(Dimens.spacingXS)
        )
    }
}


@Composable
fun EpisodeTwoLinesItem(episode: EpisodeEntity, modifier: Modifier = Modifier) {
    Row(
        modifier = modifier,
        verticalAlignment = Alignment.CenterVertically
    ) {
        RemoteImage(
            url = episode.avatarUrl,
            contentDescription = episode.name,
            modifier = Modifier
                .fillMaxWidth(0.25f)
                .aspectRatio(5f / 6f)
                .clip(MaterialTheme.shapes.small),
        )

        Column(
            verticalArrangement = Arrangement.spacedBy(Dimens.spacing2XS),
            modifier = Modifier
                .padding(Dimens.spacingS)
                .weight(1f)
        ) {
            Text(
                text = episode.name,
                style = MaterialTheme.typography.bodyMedium,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )

            Text(
                text = formatTimestamp(episode.releaseDate),
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

@Composable
fun EpisodeBigSquareItem(episode: EpisodeEntity, modifier: Modifier = Modifier) {
    Box(modifier = modifier) {
        RemoteImage(
            url = episode.avatarUrl,
            contentDescription = episode.name,
            modifier = Modifier
                .fillMaxWidth()
                .aspectRatio(4f / 3f)
                .clip(MaterialTheme.shapes.medium),
        )


        Column(
            verticalArrangement = Arrangement.spacedBy(Dimens.spacing2XS),
            modifier = Modifier
                .fillMaxWidth()
                .align(Alignment.BottomCenter)
                .padding(horizontal = Dimens.spacingS, vertical = Dimens.spacing4S)
        ) {
            Text(
                text = episode.name,
                style = MaterialTheme.typography.bodyMedium,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )

            Text(
                text = "${formatTimestamp(episode.releaseDate)} • ${formatDuration(episode.duration)}",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
        }
    }
}

@Composable
fun EpisodeQueueItem(episode: EpisodeEntity, modifier: Modifier = Modifier) {
    Card(modifier = modifier) {
        Box(modifier = Modifier.fillMaxWidth()) {
            RemoteImage(
                url = episode.avatarUrl,
                contentDescription = episode.name,
                modifier = Modifier
                    .fillMaxWidth()
                    .aspectRatio(21f / 9f)
                    .clip(MaterialTheme.shapes.medium),
            )

            Text(
                text = episode.name,
                style = MaterialTheme.typography.bodySmall,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis,
                modifier = Modifier.align(Alignment.BottomStart).padding(Dimens.spacingS)
            )
        }
    }
}
