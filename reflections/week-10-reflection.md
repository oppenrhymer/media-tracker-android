# Week 2 Reflection

**Name:** Ryan Burke
**Date:** 07/23/2026

---

## Commits This Week


**Link:** https://github.com/oppenrhymer/media-tracker-android/commit/7016e440d2eeeff6431b279149438e16d6f5c61d
---

## Code Review


**Reviewed:** Mai Moua
**Link to my review:**https://github.com/mmoua02/media-tracker-android/pull/10#discussion_r3642540014
https://github.com/mmoua02/media-tracker-android/pull/10#discussion_r3642566912
### What I Looked At
I looked at LibraryViewModel.kt, MediaDetailViewModel.kt, MediaDetailScreen.kt, and MediaApiService.kt, since they were the relevant classes used for 
our HTTP API calls.

I looked at a unit test she created to test the api calls on the LibraryViewModel, aka LibraryViewModelTest.kt.


 ---

### What I Noticed
Mai used an interesting way of building the POST body for the add to library endpoint. She created a body
based on a map, and passed it in, instead of creating a custom request data class. 

In her unit test, I noticed it was using a mocking library called mockK. It looked similar to other mocking
libraries I've seen from Java (e.g. Mockito), and the usage looked pretty similar. One of the functions here
had single quotes surrounding a function name with spaces, which I've never seen before

 ---

### Comments I Left
I praised her in the LibraryViewModel.kt for her use of the map when building the POST request's body. 

I also praised her getting to the unit test stretch goal, which I didn't manage for the week.

I didn't have any critical comments, because there simply wasn't anything wrong. She did awesome.

---

## One Thing I Understood More Deeply

One thing I took away from this week's lecture was the "fragile" nature of mobile and its HTTP requests. I 
work on desktop applications and take that sort of thing for granted, and hadn't, until now, considered the
risks in mobile. The use of the third party, more-resilient OkHTTP makes more sense now as does things like
updating the UI right away while we wait for the HTTP response, so the user's experience is more snappy.



---

## One Thing I'm Still Confused About

Suspended functions. I tried calling a suspend fun from a composable, and it complained about it not being called
from within a suspended function. I skirted the issue by making the called function not suspended, but honestly, I have
no clue what that did (apart from letting continue on my merry way).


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
