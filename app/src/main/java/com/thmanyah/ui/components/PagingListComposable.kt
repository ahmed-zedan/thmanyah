package com.thmanyah.ui.components

import androidx.compose.foundation.gestures.FlingBehavior
import androidx.compose.foundation.gestures.ScrollableDefaults
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyListState
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.paging.LoadState
import androidx.paging.compose.LazyPagingItems
import com.thmanyah.core.error.toUiMessage
import com.thmanyah.ui.theme.Dimens


@Composable
fun <T : Any> LazyPagingColumn(
    pagingItems: LazyPagingItems<T>,
    modifier: Modifier = Modifier,
    onRetry: () -> Unit = {},
    state: LazyListState = rememberLazyListState(),
    key: ((Int) -> Any)? = null,
    contentType: (index: Int) -> Any? = { null },
    contentPadding: PaddingValues = PaddingValues(Dimens.spacingM),
    verticalArrangement: Arrangement.Vertical = Arrangement.spacedBy(Dimens.spacingM),
    flingBehavior: FlingBehavior = ScrollableDefaults.flingBehavior(),
    itemContent: @Composable (T) -> Unit
) {
    LazyColumn(
        state = state,
        contentPadding = contentPadding,
        verticalArrangement = verticalArrangement,
        flingBehavior = flingBehavior,
        modifier = modifier
    ) {
        // Handle initial load error or empty state
        if (pagingItems.loadState.refresh is LoadState.Loading) {
            item {
                LoadingIndicator(
                    modifier = Modifier.fillParentMaxSize()
                )
            }
        } else if (pagingItems.loadState.refresh is LoadState.Error) {
            item {
                val errorState = pagingItems.loadState.refresh as LoadState.Error
                ErrorState(
                    message = errorState.error.toUiMessage().asString(),
                    onRetry = onRetry,
                    modifier = Modifier.fillParentMaxSize()
                )
            }
        } else if (pagingItems.itemCount == 0) {
            item {
                Text(
                    text = "Empty",
                    style = MaterialTheme.typography.bodyLarge,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.fillParentMaxSize()
                )
            }
        } else {

            items(count = pagingItems.itemCount, key = key, contentType = contentType) { index ->
                pagingItems[index]?.let { itemContent(it) }
            }

            // Append loading or error state
            pagingItems.loadState.append.let { appendState ->
                when (appendState) {
                    is LoadState.Loading -> {
                        item { LoadingIndicator(modifier = Modifier.fillMaxWidth()) }
                    }

                    is LoadState.Error -> {
                        item {
                            ErrorState(
                                message = appendState.error.toUiMessage().asString(),
                                onRetry = onRetry,
                                modifier = Modifier.fillMaxWidth()
                            )
                        }
                    }

                    else -> {
                        item {
                            Spacer(modifier = Modifier.height(Dimens.spacingL))
                        }
                    }
                }
            }
        }
    }
}
