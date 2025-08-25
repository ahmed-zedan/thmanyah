package com.thmanyah.features.dashboard.presentation.component.content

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
import com.thmanyah.features.dashboard.domain.entities.ContentEntity
import com.thmanyah.features.dashboard.domain.entities.PodcastEntity
import com.thmanyah.ui.components.RemoteImage
import com.thmanyah.ui.theme.Dimens

class PodcastRenderer : ContentRenderer {
    @Composable
    override fun RenderSquare(content: ContentEntity, modifier: Modifier) {
        val podcast = content as PodcastEntity
        PodcastSquareItem(podcast, modifier)
    }

    @Composable
    override fun RenderTwoLines(content: ContentEntity, modifier: Modifier) {
        val podcast = content as PodcastEntity
        PodcastTwoLinesItem(podcast, modifier)
    }

    @Composable
    override fun RenderBigSquare(content: ContentEntity, modifier: Modifier) {
        val podcast = content as PodcastEntity
        PodcastBigSquareItem(podcast, modifier)
    }

    @Composable
    override fun RenderQueue(content: ContentEntity, modifier: Modifier) {
        val podcast = content as PodcastEntity
        PodcastQueueItem(podcast, modifier)
    }
}

@Composable
fun PodcastSquareItem(podcast: PodcastEntity, modifier: Modifier = Modifier) {
    Column(modifier = modifier) {
        RemoteImage(
            url = podcast.avatarUrl,
            contentDescription = podcast.name,
            modifier = Modifier
                .fillMaxWidth()
                .aspectRatio(1f)
                .clip(MaterialTheme.shapes.medium),
        )

        Spacer(modifier = Modifier.height(Dimens.spacing2XS))

        Text(
            text = podcast.name,
            style = MaterialTheme.typography.bodyMedium,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
        )

        Text(
            text = "${podcast.episodeCount} episodes",
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}

@Composable
fun PodcastTwoLinesItem(podcast: PodcastEntity, modifier: Modifier = Modifier) {
    Row(
        modifier = modifier,
        verticalAlignment = Alignment.CenterVertically
    ) {
        RemoteImage(
            url = podcast.avatarUrl,
            contentDescription = podcast.name,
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
                text = podcast.name,
                style = MaterialTheme.typography.bodyMedium,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )

            Text(
                text = "${podcast.episodeCount} episodes",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }

}

@Composable
fun PodcastBigSquareItem(podcast: PodcastEntity, modifier: Modifier = Modifier) {
    Box(modifier = modifier) {
        RemoteImage(
            url = podcast.avatarUrl,
            contentDescription = podcast.name,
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
                text = podcast.name,
                style = MaterialTheme.typography.bodyMedium,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
            Text(
                text = "${podcast.episodeCount} episodes",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
        }
    }
}

@Composable
fun PodcastQueueItem(podcast: PodcastEntity, modifier: Modifier = Modifier) {
    Card(modifier = modifier) {
        Box(modifier = Modifier.fillMaxWidth()) {
            RemoteImage(
                url = podcast.avatarUrl,
                contentDescription = podcast.name,
                modifier = Modifier
                    .fillMaxWidth()
                    .aspectRatio(21f / 9f)
                    .clip(MaterialTheme.shapes.medium),
            )

            Text(
                text = podcast.name,
                style = MaterialTheme.typography.bodySmall,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis,
                modifier = Modifier
                    .align(Alignment.BottomStart)
                    .padding(Dimens.spacingS)
            )
        }
    }
}
