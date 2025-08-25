package com.thmanyah.features.dashboard.domain

import com.thmanyah.features.dashboard.domain.entities.SectionEntity
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class SectionSearchUseCase @Inject constructor(
    private val repository: DashboardRepository
) {
    suspend operator fun invoke(query: String): List<SectionEntity> {
        if (query.isBlank()) return emptyList()
        return repository.search(query)
    }
}
