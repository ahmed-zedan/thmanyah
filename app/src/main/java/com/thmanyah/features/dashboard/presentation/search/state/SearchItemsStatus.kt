package com.thmanyah.features.dashboard.presentation.search.state

import com.thmanyah.core.utils.TextResource
import com.thmanyah.features.dashboard.domain.entities.SectionEntity

sealed class SearchItemsStatus {
    data object Idle : SearchItemsStatus()
    data object Loading : SearchItemsStatus()
    data class Data(val data: List<SectionEntity>) : SearchItemsStatus()
    data class Error(val message: TextResource) : SearchItemsStatus()
}
