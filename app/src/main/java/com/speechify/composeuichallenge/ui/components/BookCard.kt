package com.speechify.composeuichallenge.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import coil3.compose.AsyncImage
import com.speechify.composeuichallenge.R
import com.speechify.composeuichallenge.data.model.Book
import com.speechify.composeuichallenge.ui.navigaiton.BookAction
import com.speechify.composeuichallenge.ui.theme.Purple40

@Composable
fun BookCard(book: Book, onActin: (BookAction) -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .height(dimensionResource(R.dimen.default_space_120)),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(.7f),
            verticalAlignment = Alignment.CenterVertically
        ) {
            AsyncImage(
                model = book.imageUrl,
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .fillMaxHeight()
                    .clip(RoundedCornerShape(dimensionResource(R.dimen.default_space_8)))
                    .aspectRatio(.75f), contentDescription = null
            )
            Spacer(modifier = Modifier.width(dimensionResource(R.dimen.default_space_16)))
            Column(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(dimensionResource(R.dimen.default_space_16))
            ) {
                Text(
                    text = book.name,
                    style = MaterialTheme.typography.titleMedium,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Text(text = book.author, style = MaterialTheme.typography.bodyMedium)
                Text(
                    text = "${book.rating}(${book.reviewCount})",
                    style = MaterialTheme.typography.bodyMedium
                )
            }
        }
        Text(
            text = stringResource(R.string.details),
            modifier = Modifier
                .clip(
                    RoundedCornerShape(
                        dimensionResource(R.dimen.default_space_16)
                    )
                )
                .background(Purple40)
                .clickable(onClick = {
                    onActin.invoke(BookAction.OpenDetails(bookId = book.id))
                })
                .padding(
                    horizontal = dimensionResource(R.dimen.default_space_16),
                    vertical = dimensionResource(R.dimen.default_space_6)
                )
        )
    }
}