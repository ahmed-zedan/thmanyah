package com.thmanyah.features.dashboard.presentation.search

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.thmanyah.core.error.toUiMessage
import com.thmanyah.core.ports.Ports
import com.thmanyah.features.dashboard.domain.SectionSearchUseCase
import com.thmanyah.features.dashboard.presentation.search.state.SearchItemsStatus
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.debounce
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.flowOn
import kotlinx.coroutines.flow.mapLatest
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock
import javax.inject.Inject

@HiltViewModel
class SearchViewModel @Inject constructor(
    private val searchUseCase: SectionSearchUseCase,
    private val ports: Ports,
) : ViewModel() {

    private val _searchQuery = MutableStateFlow("")
    val searchQuery = _searchQuery.asStateFlow()

    private val _itemsStatus = MutableStateFlow<SearchItemsStatus>(SearchItemsStatus.Idle)
    val itemsStatus = _itemsStatus.asStateFlow()

    init {
        viewModelScope.launch {
            _searchQuery
                .debounce{ if (it.isBlank()) 0L else 200L }
                .distinctUntilChanged()
                .collect { search(it) }
        }
    }

    fun onQueryChange(query: String) {
        _searchQuery.value = query
    }

    private var searchJob: Job? = null
    private var previousQuery: String? = null
    fun search(query: String) {
        if (query == previousQuery)
            return

        previousQuery = query

        searchJob?.cancel()
        searchJob = viewModelScope.launch(ports.io()) {
            try {
                _itemsStatus.value = SearchItemsStatus.Loading
                _itemsStatus.value = SearchItemsStatus.Data(searchUseCase(query))
            } catch (t: Throwable) {
                previousQuery = null
                _itemsStatus.value = SearchItemsStatus.Error(t.toUiMessage())
            }
        }
    }
}
