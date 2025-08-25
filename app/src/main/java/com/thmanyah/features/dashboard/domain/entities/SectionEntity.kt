package com.thmanyah.features.dashboard.domain.entities

data class SectionEntity(
    val name: String,
    val type: SectionType,
    val contentType: ContentType,
    val order: Int,
    val contents: List<ContentEntity>
)


// Sealed class for all content types
sealed class ContentEntity {
    abstract val id: String
    abstract val name: String
    abstract val description: String
    abstract val avatarUrl: String
}

// Podcast entity
data class PodcastEntity(
    override val id: String,
    override val name: String,
    override val description: String,
    override val avatarUrl: String,
    val episodeCount: String,
    val duration: String,
    val language: String,
    val priority: String,
    val popularityScore: String,
    val score: String
) : ContentEntity()

// Episode entity
data class EpisodeEntity(
    override val id: String,
    override val name: String,
    override val description: String,
    override val avatarUrl: String,
    val audioUrl: String,
    val separatedAudioUrl: String,
    val duration: Int,
    val episodeType: String,
    val releaseDate: String,
    val podcastId: String,
    val podcastName: String,
    val podcastPopularityScore: Int,
    val podcastPriority: Int,
    val score: Double,
) : ContentEntity()

// AudioBook entity
data class AudioBookEntity(
    override val id: String,
    override val name: String,
    override val description: String,
    override val avatarUrl: String,
    val authorName: String,
    val duration: Int,
    val language: String,
    val releaseDate: String,
    val score: Double
) : ContentEntity()

// AudioArticle entity
data class AudioArticleEntity(
    override val id: String,
    override val name: String,
    override val description: String,
    override val avatarUrl: String,
    val authorName: String,
    val duration: Int,
    val releaseDate: String,
    val score: Double
) : ContentEntity()

// Enum for section types
enum class SectionType {
    SQUARE,
    TWO_LINES_GRID,
    BIG_SQUARE,
    QUEUE;

    companion object {
        fun fromString(value: String): SectionType {
            return when (value) {
                "square" -> SQUARE
                "2_lines_grid" -> TWO_LINES_GRID
                "big_square" -> BIG_SQUARE
                "queue" -> QUEUE
                else -> SQUARE
            }
        }
    }
}

// Enum for content types
enum class ContentType {
    PODCAST,
    EPISODE,
    AUDIO_BOOK,
    AUDIO_ARTICLE,
    UNKNOWN;

    companion object {
        fun fromString(value: String): ContentType {
            return when (value) {
                "podcast" -> PODCAST
                "episode" -> EPISODE
                "audio_book" -> AUDIO_BOOK
                "audio_article" -> AUDIO_ARTICLE
                else -> UNKNOWN
            }
        }
    }
}
