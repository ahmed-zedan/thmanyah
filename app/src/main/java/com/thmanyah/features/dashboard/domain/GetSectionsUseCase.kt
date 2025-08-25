package com.thmanyah.features.dashboard.domain

import androidx.paging.PagingData
import androidx.paging.filter
import com.thmanyah.features.dashboard.domain.entities.SectionEntity
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class GetSectionsUseCase @Inject constructor(
    private val repository: DashboardRepository
) {
    operator fun invoke(): Flow<PagingData<SectionEntity>> {
        return repository.getSections()
            .map { data ->
                data.filter { section -> section.contents.isNotEmpty() }
            }
    }
}
