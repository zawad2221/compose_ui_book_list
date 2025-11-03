package com.speechify.composeuichallenge.ui.navigaiton

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.speechify.composeuichallenge.ui.screen.BookListScreen
import com.speechify.composeuichallenge.ui.screen.DetailsScreen
import com.speechify.composeuichallenge.ui.view.BookViewModel

@Composable
fun BookNavHost(
    navHostController: NavHostController,
    bookViewModel: BookViewModel,
    onAction: (BookAction) -> Unit
) {
    Scaffold(modifier = Modifier.fillMaxSize()) {
        NavHost(
            modifier = Modifier.padding(it),
            startDestination = BooksScreens.BOOK_LIST.name,
            navController = navHostController
        ) {
            composable(
                route = BooksScreens.BOOK_LIST.name
            ) {
                BookListScreen(bookViewModel, onAction = onAction)
            }
            composable(
                route = "${BooksScreens.BOOK_DETAILS.name}/{bookId}",
                arguments = listOf(
                    navArgument("bookId") { type = NavType.StringType }
                )
            ) {
                val bookId = it.arguments?.getString("bookId")
                bookViewModel.bookList.value.data?.firstOrNull { it.id == bookId }
                    ?.let { book -> DetailsScreen(book) }
            }
        }
    }
}