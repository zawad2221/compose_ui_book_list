package com.speechify.composeuichallenge.ui.view

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.speechify.composeuichallenge.data.model.Book
import com.speechify.composeuichallenge.data.network.Resource
import com.speechify.composeuichallenge.repository.BooksRepositoryImpl
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import javax.inject.Inject

@HiltViewModel
class BookViewModel @Inject constructor(
    private val boolRepositoryImpl: BooksRepositoryImpl
) : ViewModel() {
    private val _bookList = MutableStateFlow<Resource<List<Book>>>(Resource.Loading())
    val bookList = _bookList.asStateFlow()

    fun loadBookList() {
        boolRepositoryImpl.getBookListAsFlow().onEach {
            _bookList.emit(it)
        }.launchIn(viewModelScope)
    }
}