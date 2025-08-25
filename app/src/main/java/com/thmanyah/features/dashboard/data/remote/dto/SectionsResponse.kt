package com.thmanyah.features.dashboard.data.remote.dto

import com.thmanyah.features.dashboard.domain.entities.AudioArticleEntity
import com.thmanyah.features.dashboard.domain.entities.AudioBookEntity
import com.thmanyah.features.dashboard.domain.entities.ContentEntity
import com.thmanyah.features.dashboard.domain.entities.ContentType
import com.thmanyah.features.dashboard.domain.entities.EpisodeEntity
import com.thmanyah.features.dashboard.domain.entities.PodcastEntity
import com.thmanyah.features.dashboard.domain.entities.SectionEntity
import com.thmanyah.features.dashboard.domain.entities.SectionType
import kotlinx.serialization.Contextual
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class SectionsResponse(
    @SerialName("pagination")
    val pagination: PaginationDto?,
    @SerialName("sections")
    val sections: List<SectionDto>?
)

@Serializable
data class PaginationDto(
    @SerialName("next_page")
    val nextPage: String, // /home_sections?page=2
    @SerialName("total_pages")
    val totalPages: Int // 10
)

@Serializable
data class SectionDto(
    @SerialName("content")
    val content: List<SectionContentDto>,
    @SerialName("content_type")
    val contentType: String, // podcast
    @SerialName("name")
    val name: String, // Top Podcasts
    @SerialName("order")
    val order: Int, // 1
    @SerialName("type")
    val type: String // square
)


@Serializable
data class SectionContentDto(
    @SerialName("article_id")
    val articleId: String?, // article_001
    @SerialName("audio_url")
    val audioUrl: String?, // https://chrt.fm/track/138C95/prfx.byspotify.com/e/play.podtrac.com/npr-500005/ondemand.npr.org/anon.npr-mp3/npr/specials/2023/11/20231130_specials_db02f9c3-bb6f-4bdb-8121-4773a3192a82.mp3?p=500005&e=nsv2-1701376198544-s1-trailer&d=34&t=podcast&size=555094
    @SerialName("audiobook_id")
    val audiobookId: String?, // audiobook_001
    @SerialName("author_name")
    val authorName: String?,
    @SerialName("avatar_url")
    val avatarUrl: String, // https://media.npr.org/assets/img/2024/01/11/podcast-politics_2023_update1_sq-be7ef464dd058fe663d9e4cfe836fb9309ad0a4d.jpg?s=1400&c=66&f=jpg
    @SerialName("chapters")
    val chapters: List<@Contextual Any>?,
    @SerialName("description")
    val description: String, // Every weekday, NPR's best political reporters are there to explain the big news coming out of Washington and the campaign trail. They don't just tell you what happened. They tell you why it matters. Every afternoon.<br><br>Political wonks - get wonkier with The NPR Politics Podcast+. Your subscription supports the podcast and unlocks a sponsor-free feed. Learn more at plus.npr.org/politics
    @SerialName("duration")
    val duration: Int, // 2037728
    @SerialName("episode_count")
    val episodeCount: Int?, // 1750
    @SerialName("episode_id")
    val episodeId: String?, // 3d803e92-deef-5e28-9a29-d4c279b5a457
    @SerialName("episode_type")
    val episodeType: String?, // trailer
    @SerialName("free_transcript_url")
    @Contextual
    val freeTranscriptUrl: Any?, // null
    @SerialName("language")
    val language: String?, // en
    @SerialName("name")
    val name: String, // The NPR Politics Podcast
    @Contextual
    @SerialName("number")
    val number: Any?, // null
    @Contextual
    @SerialName("paid_early_access_audio_url")
    val paidEarlyAccessAudioUrl: Any?, // null
    @Contextual
    @SerialName("paid_early_access_date")
    val paidEarlyAccessDate: Any?, // null
    @SerialName("paid_exclusive_start_time")
    val paidExclusiveStartTime: Int?, // 0
    @Contextual
    @SerialName("paid_exclusivity_type")
    val paidExclusivityType: Any?, // null
    @SerialName("paid_is_early_access")
    val paidIsEarlyAccess: Boolean?, // false
    @SerialName("paid_is_exclusive")
    val paidIsExclusive: Boolean?, // false
    @SerialName("paid_is_exclusive_partially")
    val paidIsExclusivePartially: Boolean?, // false
    @SerialName("paid_is_now_early_access")
    val paidIsNowEarlyAccess: Boolean?, // false
    @Contextual
    @SerialName("paid_transcript_url")
    val paidTranscriptUrl: Any?, // null
    @SerialName("podcast_id")
    val podcastId: String?, // 1057255460
    @SerialName("podcast_name")
    val podcastName: String?, // NPR News Now
    @SerialName("podcastPopularityScore")
    val podcastPopularityScore: Int?, // 9
    @SerialName("podcastPriority")
    val podcastPriority: Int?, // 5
    @SerialName("popularityScore")
    val popularityScore: Int?, // 9
    @SerialName("priority")
    val priority: Int?, // 5
    @SerialName("release_date")
    val releaseDate: String?, // 2023-11-30T20:30:51.000Z
    @SerialName("score")
    val score: Double, // 219.2822
    @Contextual
    @SerialName("season_number")
    val seasonNumber: Any?, // null
    @SerialName("separated_audio_url")
    val separatedAudioUrl: String?
)


// Mapping function for SectionDto
fun SectionDto.toEntity(): SectionEntity {
    val contentType = ContentType.fromString(contentType)

    return SectionEntity(
        name = name,
        type = SectionType.fromString(type),
        contentType = contentType,
        order = order,
        contents = content.mapNotNull { it.toEntity(contentType) }
    )
}

fun SectionContentDto.toEntity(contentType: ContentType): ContentEntity? {
    return when {
        contentType in listOf(ContentType.PODCAST, ContentType.UNKNOWN) && podcastId != null ->
            PodcastEntity(
                id = podcastId,
                name = name,
                description = description,
                avatarUrl = avatarUrl,
                episodeCount = episodeCount?.toString() ?: "",
                duration = duration.toString(),
                language = language ?: "en",
                priority = priority?.toString() ?: "",
                popularityScore = popularityScore?.toString() ?: "",
                score = score.toString()
            )

        contentType in listOf(ContentType.EPISODE, ContentType.UNKNOWN) && episodeId != null ->
            EpisodeEntity(
                id = episodeId,
                name = name,
                description = description,
                avatarUrl = avatarUrl,
                audioUrl = audioUrl ?: "",
                separatedAudioUrl = separatedAudioUrl ?: "",
                duration = duration,
                episodeType = episodeType ?: "full",
                releaseDate = releaseDate ?: "",
                podcastId = podcastId ?: "",
                podcastName = podcastName ?: "",
                podcastPopularityScore = podcastPopularityScore ?: 0,
                podcastPriority = podcastPriority ?: 0,
                score = score,
            )

        contentType in listOf(ContentType.AUDIO_BOOK, ContentType.UNKNOWN) && audiobookId != null ->
            AudioBookEntity(
                id = audiobookId,
                name = name,
                description = description,
                avatarUrl = avatarUrl,
                authorName = authorName ?: "",
                duration = duration,
                language = language ?: "en",
                releaseDate = releaseDate ?: "",
                score = score
            )

        contentType in listOf(ContentType.AUDIO_ARTICLE, ContentType.UNKNOWN) && articleId != null ->
            AudioArticleEntity(
                id = articleId,
                name = name,
                description = description,
                avatarUrl = avatarUrl,
                authorName = authorName ?: "",
                duration = duration,
                releaseDate = releaseDate ?: "",
                score = score
            )

        else -> null
    }
}
