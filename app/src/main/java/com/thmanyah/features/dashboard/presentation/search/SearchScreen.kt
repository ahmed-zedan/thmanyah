package com.thmanyah.features.dashboard.presentation.search

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Close
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.key
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.thmanyah.features.dashboard.presentation.component.section.SectionItem
import com.thmanyah.features.dashboard.presentation.search.state.SearchItemsStatus
import com.thmanyah.ui.components.ErrorState
import com.thmanyah.ui.components.LoadingIndicator
import com.thmanyah.ui.theme.Dimens
import kotlinx.serialization.Serializable

@Serializable
data object SearchScreenRoute

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SearchScreen(
    onBack: () -> Unit,
    viewModel: SearchViewModel = hiltViewModel()
) {
    Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(innerPadding)
        ) {
            val searchQuery by viewModel.searchQuery.collectAsStateWithLifecycle()
            OutlinedTextField(
                value = searchQuery,
                onValueChange = {
                    viewModel.onQueryChange(it)
                },
                leadingIcon = {
                    IconButton(onClick = onBack) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Back"
                        )
                    }
                },
                trailingIcon = {
                    if (searchQuery.isNotBlank())
                        IconButton(onClick = { viewModel.onQueryChange("") }) {
                            Icon(
                                imageVector = Icons.Filled.Close,
                                contentDescription = "Clear"
                            )
                        }
                },
                singleLine = true,
                maxLines = 1,
                keyboardOptions = KeyboardOptions(
                    keyboardType = KeyboardType.Text,
                    imeAction = ImeAction.Search
                ),
                keyboardActions = KeyboardActions(
                    onSearch = {
                        viewModel.search(searchQuery)
                    }
                ),
                placeholder = { Text("Search") },
                shape = MaterialTheme.shapes.extraLarge,
                modifier = Modifier.fillMaxWidth()
            )

            val listStatus by viewModel.itemsStatus.collectAsStateWithLifecycle()

            LazyColumn(
                contentPadding = PaddingValues(Dimens.spacing2M),
                verticalArrangement = Arrangement.spacedBy(Dimens.spacingM),
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f)
            ) {
                when (listStatus) {
                    is SearchItemsStatus.Loading -> {
                        item {
                            LoadingIndicator(
                                modifier = Modifier.fillParentMaxSize()
                            )
                        }
                    }

                    is SearchItemsStatus.Error -> {
                        item {
                            ErrorState(
                                message = (listStatus as SearchItemsStatus.Error).message.asString(),
                                onRetry = { viewModel.search(searchQuery) },
                                modifier = Modifier.fillParentMaxSize()
                            )
                        }
                    }

                    is SearchItemsStatus.Data -> {
                        items((listStatus as SearchItemsStatus.Data).data) { section ->
                            key(section) {
                                SectionItem(
                                    section = section,
                                    modifier = Modifier.fillMaxWidth()
                                )
                            }
                        }
                    }

                    else -> Unit
                }
            }
        }
    }
}
