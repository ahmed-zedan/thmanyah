package com.thmanyah.features.dashboard.data

import androidx.paging.PagingData
import androidx.paging.flatMap
import androidx.paging.map
import com.thmanyah.features.dashboard.data.remote.DashboardRemoteSource
import com.thmanyah.features.dashboard.data.remote.GetSectionsPagingSource
import com.thmanyah.features.dashboard.data.remote.dto.toEntity
import com.thmanyah.features.dashboard.domain.DashboardRepository
import com.thmanyah.features.dashboard.domain.entities.SectionEntity
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.mapNotNull
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class DashboardRepositoryImpl @Inject constructor(
    private val remote: DashboardRemoteSource,
) : DashboardRepository {
    override fun getSections(): Flow<PagingData<SectionEntity>> {
        return GetSectionsPagingSource.load(remote)
            .map { pagingData -> pagingData.map { sectionDto -> sectionDto.toEntity() } }
    }

    override suspend fun search(query: String): List<SectionEntity> {
        return remote.search(query).map { it.toEntity() }
    }
}
