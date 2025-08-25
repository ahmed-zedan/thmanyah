package com.thmanyah.features.dashboard.data.remote

import androidx.paging.Pager
import androidx.paging.PagingConfig
import androidx.paging.PagingData
import androidx.paging.PagingSource
import androidx.paging.PagingState
import com.thmanyah.features.dashboard.data.remote.dto.SectionDto
import kotlinx.coroutines.flow.Flow

internal class GetSectionsPagingSource private constructor(
    private val remoteSource: DashboardRemoteSource,
) : PagingSource<Int, SectionDto>() {
    override fun getRefreshKey(state: PagingState<Int, SectionDto>): Int? {
        return state.anchorPosition?.let { anchorPosition ->
            val anchorPage = state.closestPageToPosition(anchorPosition)
            anchorPage?.prevKey?.plus(PAGE_OFFSET) ?: anchorPage?.nextKey?.minus(PAGE_OFFSET)
        }
    }

    override suspend fun load(params: LoadParams<Int>): LoadResult<Int, SectionDto> {
        return try {
            val page = params.key ?: START_PAGE
            val response = remoteSource.getSections(page)
            val sections = response.sections ?: emptyList()

            LoadResult.Page(
                sections,
                if (page == START_PAGE) null else (page - PAGE_OFFSET),
                if (sections.isEmpty() || response.pagination?.totalPages == page) null else (page + PAGE_OFFSET)
            )
        } catch (t: Throwable) {
            LoadResult.Error(t)
        }
    }

    internal companion object {
        private const val START_PAGE = 1
        private const val PAGE_OFFSET = 1
        private const val PAGE_SIZE = 7

        @JvmStatic
        fun load(
            remote: DashboardRemoteSource,
        ): Flow<PagingData<SectionDto>> {
            return Pager(
                config = PagingConfig(
                    pageSize = PAGE_SIZE,
                    enablePlaceholders = false
                )
            ) { GetSectionsPagingSource(remote) }
                .flow
        }
    }

}
