package com.thmanyah.features.dashboard.presentation.dashboard

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.paging.cachedIn
import com.thmanyah.features.dashboard.domain.GetSectionsUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
class DashboardViewModel @Inject constructor(
    private val getSectionUseCase: GetSectionsUseCase
): ViewModel() {

    val sections = getSectionUseCase()
        .cachedIn(viewModelScope)
}
