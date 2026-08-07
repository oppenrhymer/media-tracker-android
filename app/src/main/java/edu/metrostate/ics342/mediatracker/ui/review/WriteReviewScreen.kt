package edu.metrostate.ics342.mediatracker.ui.review

import android.util.Log
import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.Remove
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.outlined.Close
import androidx.compose.material.icons.outlined.StarBorder
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import coil.compose.AsyncImage
import edu.metrostate.ics342.mediatracker.R
import edu.metrostate.ics342.mediatracker.data.model.creatorCredit
import edu.metrostate.ics342.mediatracker.theme.DarkBackground
import edu.metrostate.ics342.mediatracker.theme.MovieContainer
import edu.metrostate.ics342.mediatracker.theme.OnMovieContainer
import edu.metrostate.ics342.mediatracker.ui.detail.getStars
import edu.metrostate.ics342.mediatracker.ui.search.MediaResultCard
import edu.metrostate.ics342.mediatracker.ui.search.MediaTypeFilterChips

// ── STUB — Students build this in Week 8 ─────────────────────────────────────
//
// Week 8 task: Build the Write Review screen.
//   1. Show a media summary at the top (cover thumbnail + title).
//   2. Build a StarRatingRow composable: 5 tappable stars, tapping star N sets rating = N.
//      Extract it as a reusable composable with (rating: Int, onRatingChange: (Int) -> Unit).
//   3. Add a multiline text field (max 500 chars) with a character counter.
//   4. Add a "Share to activity feed" checkbox (checked by default).
//   5. Disable "Post Review" until at least one star is selected.
//   6. Wire to POST /reviews on submit; navigate back on success.
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun WriteReviewScreen(
    mediaId: Int,
    onNavigateBack: () -> Unit,
    viewModel: WriteReviewViewModel = viewModel()
) {
    val pageMedia by viewModel.currMedia.collectAsState()
    val isLoading by viewModel.isLoading.collectAsState()
    val review by viewModel.review.collectAsState()
    val rating by viewModel.rating.collectAsState()
    val revText by viewModel.reviewText.collectAsState()
    val shrFeed by viewModel.shareFeed.collectAsState()

    val context = LocalContext.current

    //val reviewText by viewModel.reviewText.collectAsState()
    var reviewText by remember { mutableStateOf("")}
    var shareToFeed by remember { mutableStateOf(true)}
    val maxCharLimit = 500
    LaunchedEffect(mediaId) {
        viewModel.setMediaId(mediaId)
        viewModel.getMediaDetail()

    }
    Column(modifier = Modifier.fillMaxSize()) {

        /*Row(modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 24.dp),
            horizontalArrangement = Arrangement.SpaceEvenly, verticalAlignment = Alignment.CenterVertically ) {
            IconButton(onClick = onNavigateBack) {
                Icon(
                    imageVector = Icons.Filled.Close,
                    contentDescription = stringResource(edu.metrostate.ics342.mediatracker.R.string.action_back)
                )
            }
            Button(
                onClick  = {

                },
                enabled  = true, //TODO change to something meaningful
                modifier = Modifier
                    .height(48.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                    contentColor = MaterialTheme.colorScheme.onPrimary
                ),
                shape = RoundedCornerShape(20.dp)
            ) {
                Text("Post")

            }
        }*/
        CenterAlignedTopAppBar(

            title = {
                Text(
                    "Write Review",
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            },
            navigationIcon = {
                IconButton(onClick = onNavigateBack ) {
                    Icon(
                        imageVector = ImageVector.vectorResource(edu.metrostate.ics342.mediatracker.R.drawable.close_24dp),
                        contentDescription = "Localized description",
                        modifier = Modifier.background(MaterialTheme.colorScheme.onSecondary)
                    )
                }
            },
            actions = {
                Button(
                    onClick  = {
                        viewModel.postReview(reviewText, shareToFeed)

                    },
                    enabled  = true, //TODO change to something meaningful
                    modifier = Modifier
                        .height(34.dp)
                        .testTag("post_button"),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = MaterialTheme.colorScheme.primary,
                        contentColor = MaterialTheme.colorScheme.onPrimary
                    ),
                    shape = RoundedCornerShape(20.dp)
                ) {
                    Text("Post")

                }
            }
        )

        if (!isLoading) {
            Column(
                modifier = Modifier
                    .padding(horizontal = 24.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Spacer(Modifier.height(24.dp))
                val containerColor = when (pageMedia.mediaType) {
                    "book" -> MaterialTheme.colorScheme.primaryContainer
                    "movie" -> MovieContainer
                    else -> MaterialTheme.colorScheme.secondaryContainer
                }
                val iconTint = when (pageMedia.mediaType) {
                    "book" -> MaterialTheme.colorScheme.onPrimaryContainer
                    "movie" -> OnMovieContainer
                    else -> MaterialTheme.colorScheme.secondary
                }

                Box(
                    modifier = Modifier
                        .size(116.dp),
                    contentAlignment = Alignment.Center
                ) {
                    if (!pageMedia.coverUrl.isNullOrEmpty()) {
                        AsyncImage(
                            model = pageMedia.coverUrl,
                            contentDescription = "movie poster",
                            modifier = Modifier.fillMaxWidth()
                        )
                    } else {
                        Icon(
                            painter = painterResource(
                                when (pageMedia.mediaType) {
                                    "book" -> edu.metrostate.ics342.mediatracker.R.drawable.menu_book_24px
                                    "movie" -> edu.metrostate.ics342.mediatracker.R.drawable.movie_24px
                                    else -> R.drawable.tv_24px
                                }
                            ),
                            contentDescription = null,
                            modifier = Modifier.size(32.dp)
                                .clip(RoundedCornerShape(8.dp))
                                .background(containerColor),
                            tint = iconTint
                        )
                    }
                }

                Column(
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = pageMedia.title,
                        style = MaterialTheme.typography.titleSmall,
                        maxLines = 2,
                        overflow = TextOverflow.Ellipsis
                    )
                    Spacer(Modifier.height(2.dp))
                    Text(
                        text = pageMedia.creatorCredit(LocalContext.current),
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                    Spacer(Modifier.height(4.dp))

                }
                Text("Your rating",
                    style = MaterialTheme.typography.labelSmall,
                    color = DarkBackground,
                    modifier = Modifier.align(Alignment.Start))
                //TODO STARS HERE
                /*StarRating(rating = review.rating, onRatingChange = {
                   Log.d("WriteReviewScr","Onratingchange: " + it)

                })*/
                StarRating(rating = rating, onRatingChange = { viewModel.onRatingChange(it)})
                Spacer(Modifier.height(4.dp))
                Text("Your review",
                    style = MaterialTheme.typography.labelSmall,
                    color = DarkBackground,
                    modifier = Modifier.align(Alignment.Start) )
                OutlinedTextField(
                    value = reviewText,
                    onValueChange = { input ->
                        if (input.length <= maxCharLimit) {
                            reviewText = input
                        }
                    },
                    modifier = Modifier.fillMaxWidth().align(Alignment.Start),
                    colors = OutlinedTextFieldDefaults.colors( focusedBorderColor = MaterialTheme.colorScheme.primary),
                    shape = RoundedCornerShape(8.dp),
                    supportingText = {
                        Row(modifier = Modifier.fillMaxWidth()) {
                            Spacer(modifier = Modifier.weight(1f))
                            Text(text = "${reviewText.length} / $maxCharLimit")
                        }
                    },
                    minLines = 7,
                    maxLines = 7
                )
                Spacer(Modifier.height(4.dp))
                Box(
                    modifier = Modifier
                        .fillMaxWidth().background(MaterialTheme.colorScheme.outline)
                        .clip(RoundedCornerShape(8.dp))
                ) {
                    Checkbox(
                        checked = shareToFeed,
                        onCheckedChange = { shareToFeed = it }
                    )
                    Text(
                        text = "Share activity to feed",
                        style = MaterialTheme.typography.titleSmall
                    )
                }

            }

        } else {
            Column(
                modifier = Modifier
                    .padding(horizontal = 24.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    contentAlignment = Alignment.Center
                ) {
                    CircularProgressIndicator()
                }
            }
        }



    }
}

@Composable
private fun StarRating(rating: Int, onRatingChange: (Int)-> Unit) {
    Row {
        for (i in 1..5) {
            val icon = when {
                rating >= i          -> Icons.Filled.Star
                else                 -> Icons.Outlined.StarBorder
            }
            IconButton(onClick = { onRatingChange(i) }) {
                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    modifier = Modifier.size(34.dp),
                    tint = MaterialTheme.colorScheme.secondary,
                )
            }
        }
    }
}

@Preview
@Composable
fun showWriteReview() {
    WriteReviewScreen(
        3,
        onNavigateBack = {}
    )
}
