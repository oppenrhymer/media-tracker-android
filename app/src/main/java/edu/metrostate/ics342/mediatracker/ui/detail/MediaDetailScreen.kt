package edu.metrostate.ics342.mediatracker.ui.detail

import android.R.attr.iconTint
import androidx.compose.foundation.Image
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
import androidx.compose.material.icons.filled.Book
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import edu.metrostate.ics342.mediatracker.R
import edu.metrostate.ics342.mediatracker.data.model.Media
import edu.metrostate.ics342.mediatracker.data.model.creatorCredit
import edu.metrostate.ics342.mediatracker.theme.DarkBackground
import edu.metrostate.ics342.mediatracker.theme.MovieContainer
import edu.metrostate.ics342.mediatracker.theme.OnMovieContainer
import edu.metrostate.ics342.mediatracker.theme.PrimaryContainer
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
    onWriteReview: (Int) -> Unit
) {
    val testMedia = Media(id = 10, mediaType = "book",  title = "Neuromancer",                                author = "William Gibson",          publishedYear = 1984, averageRating = 4.2f, ratingCount = 876,  genres = listOf("Science Fiction", "Cyberpunk"))
    val testMediaDescription = "A book about computer ghosts and console cowboys.\nA book about computer ghosts and console cowboys.\nA book about computer ghosts and console cowboys."
    val coverUrl = "https://image.tmdb.org/t/p/w300/tHhxWxge06goXU6ZQH1hj7vK8Hd.jpg"
    /*LaunchedEffect(mediaId) {
        viewModel.setMediaId(mediaId)
    }*/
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
                IconButton(onClick = { /* do something */ }) {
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
        Column(
            modifier = Modifier
                .padding(horizontal = 24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(Modifier.height(24.dp))
            val containerColor = when (testMedia.mediaType) {
                "book"  -> MaterialTheme.colorScheme.primaryContainer
                "movie" -> MovieContainer
                else    -> MaterialTheme.colorScheme.secondaryContainer
            }
            val iconTint = when (testMedia.mediaType) {
                "book"  -> MaterialTheme.colorScheme.onPrimaryContainer
                "movie" -> OnMovieContainer
                else    -> MaterialTheme.colorScheme.secondary
            }

            Box(
                modifier = Modifier
                    .size(72.dp)
                    .clip(RoundedCornerShape(8.dp))
                    .background(containerColor),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    painter = painterResource(
                        when (testMedia.mediaType) {
                            "book" -> edu.metrostate.ics342.mediatracker.R.drawable.menu_book_24px
                            "movie" -> edu.metrostate.ics342.mediatracker.R.drawable.movie_24px
                            else -> R.drawable.tv_24px
                        }
                    ),
                    contentDescription = null,
                    modifier = Modifier.size(32.dp),
                    tint = iconTint
                )
            }

            Column(
                horizontalAlignment = Alignment.CenterHorizontally) {
                Text(
                    text = testMedia.title,
                    style = MaterialTheme.typography.titleSmall,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )
                Spacer(Modifier.height(2.dp))
                Text(
                    text = testMedia.creatorCredit(LocalContext.current),
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Spacer(Modifier.height(4.dp))
                Row(modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.Center) {
                    Text(
                        text = buildString {
                            append(getStars(testMedia.averageRating) + "${"%.1f".format(testMedia.averageRating)}")

                        },
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.tertiary
                    )
                    Text("(" + testMedia.ratingCount.toString() + ")",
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
                    onClick = {},
                    modifier = Modifier
                        .fillMaxWidth(),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = MaterialTheme.colorScheme.primary,
                        contentColor = MaterialTheme.colorScheme.onPrimary
                    ),
                    shape = RoundedCornerShape(20.dp),

                ) {
                    Icon(Icons.Default.Add, contentDescription = "plus sign")
                    Text("Want to")

                }
                OutlinedButton(
                    onClick  = {  },
                    modifier = Modifier.fillMaxWidth(),
                    colors   = ButtonDefaults.outlinedButtonColors(
                        contentColor = MaterialTheme.colorScheme.primary
                    ),
                    shape = RoundedCornerShape(20.dp)
                ) {
                    Icon(Icons.Default.FavoriteBorder, contentDescription = "favorite border")
                    Text("Save") }



            }

        }
        Text("About",
            style = MaterialTheme.typography.labelSmall,
            color = DarkBackground )
        Text(testMediaDescription,
            style = MaterialTheme.typography.labelSmall,
            color = DarkBackground)

        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceEvenly) {
            Column(horizontalAlignment = Alignment.CenterHorizontally,modifier = Modifier.background(
                MaterialTheme.colorScheme.primaryContainer).padding(horizontal = 26.dp, vertical = 12.dp)

                ) {


                    Text(
                        "YEAR", style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Text(
                        testMedia.publishedYear.toString(),
                        style = MaterialTheme.typography.labelSmall
                    )

            }
            Column(horizontalAlignment = Alignment.CenterHorizontally,modifier = Modifier.background(
                MaterialTheme.colorScheme.primaryContainer).padding(horizontal = 26.dp, vertical = 12.dp)) {
                Text(getMediaTypeCount(testMedia.mediaType), style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant)
                Text("TEMP", style = MaterialTheme.typography.labelSmall)
            }
            Column(horizontalAlignment = Alignment.CenterHorizontally,modifier = Modifier.background(
                MaterialTheme.colorScheme.primaryContainer).padding(horizontal = 26.dp, vertical = 12.dp)) {
                Text("GENRE", style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant)
                Text(testMedia.genres.get(0), style = MaterialTheme.typography.labelSmall)
            }
        }
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text("REVIEWS (32)", style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant)
            TextButton(onClick = { onWriteReview }) {
                Text("+ Write Review")
            }
        }
        FakeReviewCard(testMedia, name = "George", rating = 4.8f, reviewText = "Great job!", onClick = {})
        FakeReviewCard(testMedia, name = "on_the_case", rating = 3.8f, reviewText = "Awesome book to read", onClick = {})
        FakeReviewCard(testMedia, name = "losermedia444", rating = 1.8f, reviewText = "I never learned to read", onClick = {})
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

fun getMediaTypeCount(mediaType: String) : String {
    return when(mediaType) {
        "book" -> "PAGES"
        "movie" -> "LENGTH"
        "show" -> "LENGTH"
        else -> "PAGES"
    }
}

@Composable
fun FakeReviewCard(
    media: Media,
    name: String,
    rating: Float,
    reviewText: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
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
            val containerColor = when (media.mediaType) {
                "book"  -> MaterialTheme.colorScheme.primaryContainer
                "movie" -> MovieContainer
                else    -> MaterialTheme.colorScheme.secondaryContainer
            }
            val iconTint = when (media.mediaType) {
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
                    Text("2d ago",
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
                Text(reviewText,
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant)
            }
        }
    }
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
