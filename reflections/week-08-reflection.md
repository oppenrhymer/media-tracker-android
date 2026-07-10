# Week 2 Reflection

**Name:** Ryan Burke
**Date:** 07/9/2026

---

## Commits This Week


**Link:** https://github.com/oppenrhymer/media-tracker-android/commit/b2e54a4eace02ee2814e59e38feb196a5492ebce
https://github.com/oppenrhymer/media-tracker-android/commit/db0deb720e5c8ae0f794b625066e9729263818b1
https://github.com/oppenrhymer/media-tracker-android/commit/af7640f81a94f52809a7062eba573584bd09dc93
---

## Code Review


**Reviewed:** Diego Godinez
**Link to my review:**
https://github.com/dgodinez227/media-tracker-android/commit/4303d8067d22ebaf64691b1feeca29c58c257986#r191895808
https://github.com/dgodinez227/media-tracker-android/pull/9/changes/b9b2c5c6e41779bc760fcecffcf95e1f75ddd7fa#r3556020296

### What I Looked At
Diego was still working on the week 8 code while I was working on the review. So, I could only review code from his latest
commits. Media.kt was one of the files I looked at.

After he got his pull request, I looked at his MediaDetailViewModel.kt, because it was the core of what we worked on this week
with getting the GET /media/{id} endpoint set up.

 ---

### What I Noticed
In Media.kt, I noticed that it was missing the expanded fields from the GET /media/{it} endpoint.

In MediaDetailViewModel.kt, I noticed how slick his handling of the /media/{it} request response looked. He used
a when statement to deal with all of the different types of results, e.g. valid, 404, network error.

 ---

### Comments I Left
In Media.kt, I reminded Diego to add the fields that were missing from the data class, which would be needed
when deserializing the json returned from the endpoint.
I also complemented him on his handling of the GET response, in MediaDetailViewModel.kt. It looked way 
better than my jury-rigged way of dealing with the 404.

---

## One Thing I Understood More Deeply


For the GET /media/{id} endpoint, it can return a 404, if for some reason, the mediaId doesn't exist in the 
DB. I had to find a creative solution to how to deal with that on the front end. I ended up returning a "dummy"
Media object, when a 404 is encountered, with a -404 as the mediaId. Then, in the MediaDetailScreen viewModel, 
it checks if the mediaId is -404; if so, it flips a mediaNotFound boolean to true, and the front end displays an error
message. The frontend also will not draw anything other than the back button, because in the same if block
as the error message, I used "return" to short-circuit the composable. I was not sure that that would work
when I compiled, but it turns out it is a clever way to get out of the rest of the composable code, if needed.




---

## One Thing I'm Still Confused About

The ? mark syntax for nullable items. We've glossed over it before, and there are times where I'll use it and
it *just* works, but I have no idea what it means and it feels like magic to use it... which is frustrating,
because I want to know what the code I write does.

After tonight, I think I'm going to spend some off-class time in the Kotlin doc looking this up.

---

## Anything Else *(optional)*

Nothing this week.


---

## Rubric

*You don't need to self-assess — this is here so you know what I'm looking at.*

| Section | Points | Full Credit | Half Credit | No Credit |
|:---|:---:|:---|:---|:---|
| **Reflection** | 10 | Specific, honest responses to "More Deeply" and "Still Confused" sections. Shows genuine thinking — not just "I learned X." | Responses are present but vague or generic ("I got better at Compose"). | Missing or one-word answers. |
| **Code Review** | 10 | Specific observation about the code with explanation of why it matters (or a substantive positive comment). Link to review present and verified. | A question or comment that shows you read the code, but lacks explanation. | "Looks good!" or equivalent. Missing link. Review not found on GitHub. |
| **Total** | **20** | | | |

**A note on the code review score:** I check that the review actually exists on GitHub before grading. The written summary here and the GitHub comment should match. If the review isn't there, the written summary can't earn credit.
