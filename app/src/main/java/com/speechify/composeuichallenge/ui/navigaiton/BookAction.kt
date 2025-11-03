package com.speechify.composeuichallenge.ui.navigaiton

sealed interface BookAction {
    data class OpenDetails(val bookId: String) : BookAction
}