package com.thmanyah.features.dashboard.data.remote.dto

import com.thmanyah.features.dashboard.domain.entities.ContentEntity
import com.thmanyah.features.dashboard.domain.entities.ContentType
import com.thmanyah.features.dashboard.domain.entities.PodcastEntity
import com.thmanyah.features.dashboard.domain.entities.SectionEntity
import com.thmanyah.features.dashboard.domain.entities.SectionType
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class SectionSearchResponse(
    @SerialName("sections")
    val sections: List<SectionSearchDto>
)

@Serializable
data class SectionSearchDto(
    @SerialName("content")
    val content: List<SectionSearchContentDto>,
    @SerialName("content_type")
    val contentType: String, // in
    @SerialName("name")
    val name: String, // B
    @SerialName("order")
    val order: String, // ex magna reprehenderit
    @SerialName("type")
    val type: String // Ut
)

@Serializable
data class SectionSearchContentDto(
    @SerialName("avatar_url")
    val avatarUrl: String, // https://avatars.githubusercontent.com/u/74193730
    @SerialName("description")
    val description: String, // Boston's most advanced compression wear technology increases muscle oxygenation, stabilizes active muscles
    @SerialName("duration")
    val duration: String, // 41905
    @SerialName("episode_count")
    val episodeCount: String, // 59
    @SerialName("language")
    val language: String, // pariatur Lorem
    @SerialName("name")
    val name: String, // Incredible Granite Hat
    @SerialName("podcast_id")
    val podcastId: String, // db47e50e-1e56-41cf-842d-f99ee02fc922
    @SerialName("popularityScore")
    val popularityScore: String, // tempor dolore
    @SerialName("priority")
    val priority: String, // elit Ut anim Excepteur
    @SerialName("score")
    val score: String // nulla consequat sunt pariatur
)

// Mapping function for SectionDto
fun SectionSearchDto.toEntity(): SectionEntity {
    val contentType = ContentType.fromString(contentType)

    return SectionEntity(
        name = name,
        type = SectionType.entries.random(),
        contentType = contentType,
        order = order.toIntOrNull() ?: 0,
        contents = content.mapNotNull { it.toEntity() }
    )
}

fun SectionSearchContentDto.toEntity(): ContentEntity? {
    return PodcastEntity(
        id = podcastId,
        name = name,
        description = description,
        avatarUrl = avatarUrl,
        episodeCount = episodeCount,
        duration = duration,
        language = language,
        priority = priority,
        popularityScore = popularityScore,
        score = score
    )
}
