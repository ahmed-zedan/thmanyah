package com.thmanyah.features.dashboard.domain

import androidx.paging.PagingData
import com.thmanyah.features.dashboard.domain.entities.SectionEntity
import kotlinx.coroutines.flow.Flow

interface DashboardRepository  {
    fun getSections(): Flow<PagingData<SectionEntity>>
    suspend fun search(query: String): List<SectionEntity>
}
