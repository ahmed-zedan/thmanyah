package com.thmanyah.features.dashboard.data.remote

import com.thmanyah.core.network.RemoteClient
import com.thmanyah.features.dashboard.data.remote.dto.SectionDto
import com.thmanyah.features.dashboard.data.remote.dto.SectionSearchDto
import com.thmanyah.features.dashboard.data.remote.dto.SectionSearchResponse
import com.thmanyah.features.dashboard.data.remote.dto.SectionsResponse
import io.ktor.client.call.body
import io.ktor.client.request.get
import io.ktor.client.request.parameter
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class DashboardRemoteSourceImpl @Inject constructor(
    private val remote: RemoteClient
) : DashboardRemoteSource {

    override suspend fun getSections(page: Int): SectionsResponse {
        return remote.client.get("https://api-v2-b2sit6oh3a-uc.a.run.app/home_sections") {
            parameter("page", page)
        }.body()
    }

    override suspend fun search(query: String): List<SectionSearchDto> {
        return remote.client.get("https://mock.apidog.com/m1/735111-711675-default/search") {
            parameter("query", query)
        }.body<SectionSearchResponse>().sections
    }
}
