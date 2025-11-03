package com.speechify.composeuichallenge.ui.screen

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.expandVertically
import androidx.compose.animation.shrinkVertically
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.dimensionResource
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.speechify.composeuichallenge.R
import com.speechify.composeuichallenge.data.network.Resource
import com.speechify.composeuichallenge.ui.components.BookCard
import com.speechify.composeuichallenge.ui.navigaiton.BookAction
import com.speechify.composeuichallenge.ui.theme.PurpleGrey80
import com.speechify.composeuichallenge.ui.view.BookViewModel

@Composable
fun BookListScreen(viewModel: BookViewModel, onAction: (BookAction) -> Unit) {
    val bookList = viewModel.bookList.collectAsStateWithLifecycle()
    var searchQuery by remember { mutableStateOf("") }
    var bookListToShow by remember { mutableStateOf(bookList.value.data) }

    LaunchedEffect(bookList.value, searchQuery) {
        bookListToShow = if (searchQuery.isEmpty()) {
            bookList.value.data
        } else {
            bookList.value.data?.filter { it.name.contains(searchQuery, true) }
        }
    }

    when (val data = bookList.value) {
        is Resource.Error -> {

        }

        is Resource.Loading -> {
            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                CircularProgressIndicator()
            }
        }

        is Resource.Success -> {
            Column(modifier = Modifier.fillMaxSize()) {
                TextField(
                    colors = TextFieldDefaults.colors(
                        focusedContainerColor = PurpleGrey80,
                        unfocusedContainerColor = PurpleGrey80,
                        disabledContainerColor = PurpleGrey80,
                        focusedIndicatorColor = PurpleGrey80,
                        unfocusedIndicatorColor = PurpleGrey80,
                        disabledIndicatorColor = PurpleGrey80,
                        cursorColor = PurpleGrey80
                    ),
                    textStyle = MaterialTheme.typography.bodyLarge.copy(color = Color.Black),
                    value = searchQuery,
                    onValueChange = {
                        searchQuery = it
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(dimensionResource(R.dimen.default_space_8)),
                    placeholder = {
                        Text(
                            text = "Search for books...",
                            style = MaterialTheme.typography.bodyLarge.copy(color = Color.Black),
                        )
                    },
                    singleLine = true,
                    shape = RoundedCornerShape(dimensionResource(R.dimen.default_space_16))
                )
                Spacer(modifier = Modifier.height(dimensionResource(R.dimen.default_space_20)))
                LazyColumn(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(horizontal = dimensionResource(R.dimen.default_space_16)),
                    verticalArrangement = Arrangement.spacedBy(
                        dimensionResource(R.dimen.default_space_16)
                    )
                ) {
                    items(bookListToShow ?: listOf()) {
                        AnimatedVisibility(
                            visible = true,
                            enter = expandVertically() + expandVertically(),
                            exit = shrinkVertically() + shrinkVertically()
                        ) { BookCard(it, onActin = onAction) }
                    }
                }
            }
        }
    }
}