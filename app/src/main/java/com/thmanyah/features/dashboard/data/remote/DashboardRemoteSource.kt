package com.thmanyah.features.dashboard.data.remote

import com.thmanyah.features.dashboard.data.remote.dto.SectionSearchDto
import com.thmanyah.features.dashboard.data.remote.dto.SectionsResponse

interface DashboardRemoteSource {
    suspend fun getSections(page: Int): SectionsResponse
    suspend fun search(query: String): List<SectionSearchDto>
}
