package edu.metrostate.ics342.mediatracker.ui.detail

import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material.icons.filled.Remove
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
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import coil.compose.AsyncImage
import edu.metrostate.ics342.mediatracker.R
import edu.metrostate.ics342.mediatracker.data.model.Media
import edu.metrostate.ics342.mediatracker.data.model.MediaDetail
import edu.metrostate.ics342.mediatracker.data.model.Review
import edu.metrostate.ics342.mediatracker.data.model.creatorCredit
import edu.metrostate.ics342.mediatracker.theme.DarkBackground
import edu.metrostate.ics342.mediatracker.theme.MovieContainer
import edu.metrostate.ics342.mediatracker.theme.OnMovieContainer
import java.time.LocalDate
import java.time.temporal.ChronoUnit
import kotlin.math.abs
import kotlin.math.roundToInt

// ── STUB — Students build this in Week 7 ─────────────────────────────────────
//
// Week 7 task: Build the Media Detail screen.
//   1. Receive mediaId from the navigation argument (typed Int — see NavGraph).
//   2. Call GET /media/{mediaId} to load full details.
//   3. Display: cover image, title, creator credit, metadata grid, genre chips,
//      average rating, description, and a library status control.
//   4. Display the reviews list from GET /reviews?mediaId={id}.
//   5. Handle loading and error states (full-screen — no half-built screens).
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MediaDetailScreen(
    mediaId: Int,
    onNavigateBack: () -> Unit,
    onWriteReview: (Int) -> Unit,
    viewModel: MediaDetailViewModel = viewModel()
) {
    val pageMedia by viewModel.currMedia.collectAsState()
    val isLoading by viewModel.isLoading.collectAsState()
    val mediaNotFound by viewModel.mediaNotFound.collectAsState()
    val reviews by viewModel.reviews.collectAsState()
    val hasReviewedIndex by viewModel.hasReviewedIndex.collectAsState()
    val inLibrary by viewModel.isInLibrary.collectAsState()
    val inFavorites by viewModel.isInFavorites.collectAsState()

    val context = LocalContext.current


    val testMedia = Media(id = 10, mediaType = "book",  title = "Neuromancer",                                author = "William Gibson",          publishedYear = 1984, averageRating = 4.2f, ratingCount = 876,  genres = listOf("Science Fiction", "Cyberpunk"))
    val testMediaDescription = "A book about computer ghosts and console cowboys.\nA book about computer ghosts and console cowboys.\nA book about computer ghosts and console cowboys."
    val coverUrl = "https://image.tmdb.org/t/p/w300/tHhxWxge06goXU6ZQH1hj7vK8Hd.jpg"
    LaunchedEffect(mediaId) {
        viewModel.setMediaId(mediaId)
        viewModel.getMediaDetail()
    }
    /*Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Text(stringResource(edu.metrostate.ics342.mediatracker.R.string.detail_not_implemented, mediaId),
            textAlign = androidx.compose.ui.text.style.TextAlign.Center)
    }*/
    Column(modifier = Modifier.fillMaxSize()) {
        TopAppBar(
            title = { "" },
            navigationIcon = {
                IconButton(onClick = { onNavigateBack() }) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                        contentDescription = "Localized description"
                    )
                }
            },
            actions = {
                IconButton(onClick = { /* do something */ }) {
                    Icon(
                        imageVector = Icons.Filled.MoreVert,
                        contentDescription = "Localized description"
                    )
                }
            })
        if (mediaNotFound) {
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
                    Text("TITLE NOT FOUND.\nPlease go back and try again!", style = MaterialTheme.typography.titleLarge)
                }
            }
            return
        }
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
                    /*Icon(
                        painter = painterResource(
                            when (pageMedia.mediaType) {
                                "book" -> edu.metrostate.ics342.mediatracker.R.drawable.menu_book_24px
                                "movie" -> edu.metrostate.ics342.mediatracker.R.drawable.movie_24px
                                else -> R.drawable.tv_24px
                            }
                        ),
                        contentDescription = null,
                        modifier = Modifier.size(32.dp),
                        tint = iconTint
                    )*/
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
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.Center
                    ) {
                        Text(
                            text = buildString {
                                append(
                                    getStars(pageMedia.averageRating) + "${
                                        "%.1f".format(
                                            pageMedia.averageRating
                                        )
                                    }"
                                )

                            },
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.tertiary
                        )
                        Text(
                            "(" + pageMedia.ratingCount.toString() + ")",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 8.dp)
                        .horizontalScroll(state = rememberScrollState()),
                    horizontalArrangement = Arrangement.SpaceEvenly
                ) {


                    Button(
                        onClick = {
                            val result = viewModel.putIntoLibrary()
                            Toast.makeText(context, result, Toast.LENGTH_SHORT).show()
                                  },
                        modifier = Modifier
                            .fillMaxWidth(),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = MaterialTheme.colorScheme.primary,
                            contentColor = MaterialTheme.colorScheme.onPrimary
                        ),
                        shape = RoundedCornerShape(20.dp),

                        ) {
                        when (inLibrary) {
                            false -> { Icon(Icons.Default.Add, contentDescription = "plus sign")
                                    Text("Want to")}
                            else -> {Icon(Icons.Default.Remove, contentDescription = "minus sign")
                                    Text("Don't Want to")}
                        }


                    }
                    OutlinedButton(
                        onClick = { viewModel.saveToFavorites()},
                        modifier = Modifier.fillMaxWidth(),
                        colors = ButtonDefaults.outlinedButtonColors(
                            contentColor = MaterialTheme.colorScheme.primary
                        ),
                        shape = RoundedCornerShape(20.dp)
                    ) {
                        when (inFavorites) {
                            false -> { Icon(Icons.Default.FavoriteBorder, contentDescription = "favorite border")
                                Text("Save")}
                            else -> {Icon(Icons.Default.Favorite, contentDescription = "favorite")
                                Text("Defavorite")}
                        }

                    }


                }

            }

            Text("About",
                style = MaterialTheme.typography.labelSmall,
                color = DarkBackground )
            pageMedia.description?.let {
                Text(it,
                    style = MaterialTheme.typography.labelSmall,
                    color = DarkBackground)
            }

            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceEvenly) {
                Column(horizontalAlignment = Alignment.CenterHorizontally,modifier = Modifier.background(
                    MaterialTheme.colorScheme.primaryContainer).padding(horizontal = 26.dp, vertical = 12.dp)

                    ) {


                        Text(
                            "YEAR", style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Text(
                            pageMedia.publishedYear.toString(),
                            style = MaterialTheme.typography.labelSmall
                        )

                }
                Column(horizontalAlignment = Alignment.CenterHorizontally,modifier = Modifier.background(
                    MaterialTheme.colorScheme.primaryContainer).padding(horizontal = 26.dp, vertical = 12.dp)) {
                    Text(getMediaTypeCount(pageMedia.mediaType), style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant)
                    Text(getMediaTypeCountValue(pageMedia), style = MaterialTheme.typography.labelSmall)
                }
                Column(horizontalAlignment = Alignment.CenterHorizontally,modifier = Modifier.background(
                    MaterialTheme.colorScheme.primaryContainer).padding(horizontal = 26.dp, vertical = 12.dp)) {
                    Text("GENRE", style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant)
                    //Text(pageMedia.genres.ifEmpty ?: "?", style = MaterialTheme.typography.labelSmall)
                    val genreText = buildString {
                        pageMedia.genres?.forEach {
                            append(it + "/")

                        }

                    }
                    Text(genreText.dropLast(1), style = MaterialTheme.typography.labelSmall)

                }
            }
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text("REVIEWS (" + reviews.size + ")", style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant)
                if (hasReviewedIndex == -1) {
                    TextButton(onClick = { onWriteReview(mediaId) }) {
                        Text("+ Write Review")
                    }
                }
            }
            if (reviews.size > 0) {
                if (hasReviewedIndex != -1) {
                    FakeReviewCard(reviews.get(hasReviewedIndex).media, reviews.get(hasReviewedIndex).id, name = reviews.get(hasReviewedIndex).user?.displayName ?: "", reviews.get(hasReviewedIndex).rating,
                        reviews.get(hasReviewedIndex).reviewText, reviews.get(hasReviewedIndex).createdAt, true, onClick = {}, onEditReview = { onWriteReview(it)}, viewModel = viewModel )
                }
                reviews.forEachIndexed { index, it ->
                    if (hasReviewedIndex != -1 && index != hasReviewedIndex) {
                        FakeReviewCard(
                            it.media,
                            it.id,
                            name = it.user?.displayName ?: "",
                            it.rating,
                            it.reviewText,
                            it.createdAt,
                            false,
                            onClick = {},
                            onEditReview = { it },
                            viewModel = viewModel)
                    }
                }
            } else {
                Text("Be the first to review!", style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant)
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
        //FakeReviewCard(pageMedia, name = "George", rating = 4.8f, reviewText = "Great job!", onClick = {})
        //FakeReviewCard(pageMedia, name = "on_the_case", rating = 3.8f, reviewText = "Awesome book to read", onClick = {})
        //FakeReviewCard(pageMedia, name = "losermedia444", rating = 1.8f, reviewText = "I never learned to read", onClick = {})

    }
}

fun getStars(score: Float) : String {
    var i = 0
    val text = buildString {
        while (i < score.roundToInt()) {
            append("★")
            i++
        }
    }
    return text
}

fun getStars(score: Int) : String {
    var i = 0
    val text = buildString {
        while (i < score) {
            append("★")
            i++
        }
    }
    return text
}

fun getMediaTypeCount(mediaType: String) : String {
    return when(mediaType) {
        "book" -> "PAGES"
        "movie" -> "LENGTH (min)"
        "show" -> "EPISODES"
        else -> "PAGES"
    }
}

fun getMediaTypeCountValue(pageMedia: MediaDetail) : String {
    return when(pageMedia.mediaType) {
        "book" -> pageMedia.pageCount.toString()
        "movie" -> pageMedia.runtimeMinutes.toString()
        "show" -> pageMedia.episodeCount.toString()
        else -> ""
    }
}

@Composable
fun FakeReviewCard(
    media: Media?,
    reviewId: Int,
    name: String,
    rating: Int,
    reviewText: String?,
    createdAt: String,
    edit: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    onEditReview: (Int)-> Unit,
    viewModel: MediaDetailViewModel
) {
    var showDeleteDialog by remember { mutableStateOf(false)}
    Card(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 4.dp)
            .clickable { onClick() },
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Row(
            modifier = Modifier.padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            val containerColor = when (media?.mediaType) {
                "book"  -> MaterialTheme.colorScheme.primaryContainer
                "movie" -> MovieContainer
                else    -> MaterialTheme.colorScheme.secondaryContainer
            }
            val iconTint = when (media?.mediaType) {
                "book"  -> MaterialTheme.colorScheme.onPrimaryContainer
                "movie" -> OnMovieContainer
                else    -> MaterialTheme.colorScheme.secondary
            }

            Box(
                modifier = Modifier
                    .size(42.dp)
                    .clip(RoundedCornerShape(64.dp))
                    .background(containerColor),
                contentAlignment = Alignment.Center
            ) {
                Surface(color = MaterialTheme.colorScheme.primaryContainer,
                    modifier = Modifier.fillMaxSize()) {
                    Box(contentAlignment = Alignment.Center) {
                        Text(name.firstOrNull()?.toString() ?: "?",
                            style = MaterialTheme.typography.headlineMedium,
                            color = MaterialTheme.colorScheme.onPrimaryContainer)
                    }
                }
            }

            Spacer(Modifier.width(12.dp))

            Column(modifier = Modifier.weight(1f)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(
                        text = "@" + name,
                        style = MaterialTheme.typography.titleSmall,
                        maxLines = 2,
                        overflow = TextOverflow.Ellipsis
                    )
                    Text(getDaysAgo(createdAt).toString() + "d ago",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant)
                }
                Spacer(Modifier.height(2.dp))
                Text(
                    text = buildString {
                        append(getStars(rating))

                    },
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.tertiary
                )
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(
                        reviewText.toString(),
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    if (edit) {
                        Button(
                            onClick = {
                                onEditReview(media?.id ?: -1)
                            },
                            colors = ButtonDefaults.buttonColors(
                                containerColor = MaterialTheme.colorScheme.primary,
                                contentColor = MaterialTheme.colorScheme.onPrimary
                            ),
                            shape = RoundedCornerShape(20.dp),

                            ) {
                            Text("Edit")

                        }
                        Button(
                            onClick = {
                                showDeleteDialog = true
                            },
                            colors = ButtonDefaults.buttonColors(
                                containerColor = MaterialTheme.colorScheme.primary,
                                contentColor = MaterialTheme.colorScheme.onPrimary
                            ),
                            shape = RoundedCornerShape(20.dp),

                            ) {
                            Text("Delete")

                        }
                        if (showDeleteDialog) {
                            AlertDialog(
                                onDismissRequest = {
                                    showDeleteDialog = false
                                }, // Handles clicking outside or back button
                                title = { Text(text = "Confirm Action") },
                                text = { Text(text = "Are you sure you want to permanently delete this review?") },
                                confirmButton = {
                                    TextButton(onClick = {
                                        showDeleteDialog = false
                                        viewModel.deleteReview(reviewId)
                                    }) {
                                        Text("Confirm")
                                    }
                                },
                                dismissButton = {
                                    TextButton(onClick = { showDeleteDialog = false }) {
                                        Text("Cancel")
                                    }
                                }
                            )
                        }
                    }
                }
            }

        }
    }
}
fun getDaysAgo(strDate: String): Long {
    val year = strDate.substring(0,4).toInt()
    val month = strDate.substring(5,7).toInt()
    val day = strDate.substring(8,10).toInt()
    val dateAdded = LocalDate.of(year, month, day)
    return abs(dateAdded.until(LocalDate.now(), ChronoUnit.DAYS))
}
@Preview
@Composable
fun MediaDetailSCreenPreview() {
    MediaDetailScreen(
        mediaId = 1,
        onNavigateBack = {},
        onWriteReview = {}
    )
}
