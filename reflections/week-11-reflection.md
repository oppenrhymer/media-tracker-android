# Week 11 Reflection — Bonus Feature Sprint (Week 1 of 2)

*This week's reflection is different from the standard template. We're not doing Profile this week — instead, this is the first of two weeks building your assigned bonus feature (Write Review, Quotes, or Priorities). See `reflection-instructions.md` for naming/submission rules, which are unchanged; only the content below differs.*

**Name:** Ryan Burke    
**Date:** 7-30-2026
**My assigned bonus feature:** *(Write Review)*

---

## Commits This Week


**Link:**https://github.com/oppenrhymer/media-tracker-android/pull/11/changes/1ed1103da09bce114848ca20becfef10cfa81bde

---

## Code Review

<!-- Code review continues as normal — same pod rotation, regardless of which bonus feature you or your pod mate are building. -->

**Reviewed:** *Diego Godinez*
**Link to my review:**https://github.com/dgodinez227/media-tracker-android/pull/11#discussion_r3687633124
https://github.com/dgodinez227/media-tracker-android/pull/11#discussion_r3687587587

### What I Looked At

Diego was tasked with adding a page for adding/tracking priority levels for media. As such, I looked at Priority.kt, which is the 
model for the CRUD operations, I looked at the apis/calls he added to MediaApiService.kt/DefaultMediaRepository.kt, and the PrioritiesScreen.kt,
where the frontend sits.

### What I Noticed

I noticed that he was able to get the frontend set up, and stubbed out most of the backend. He still needs to implement the
api request, and handle the data coming back. 
I noticed some hardcoded FontWeights in PrioritiesScreen.kt.
I did notice a reference to the class UpdatePriorityRequest, in his MediaApiService.kt, that isn't present in his commit.
If he, or a colleague, would try to pull this branch and build, it would fail. And then I re-read Priority.kt and saw that it was a sub-
data class... I think it is time for bed. 

### Comments I Left
Reminded him to use the type.kt types instead of hardcoding font weights.
Praised him for using the strings.xml for his strings instead of hardcoding them, like I did.

---

## Bonus Feature Progress



**What's working:**
-Was able to get the entire frontend (WriteReviewScreen.kt) completed, including a working star rating row and shareToFeed checkbox, using real media
data from the backend.
-Was able to get the POST reviews endpoint implemented and wired into the frontend.
-Had previously wired the GET reviews endpoint to MediaDetailScreen; so, real reviews are showing on the page.

**What's still stubbed, fake, or not started:**
Nothing is stubbed or fake regarding the WriteReviewScreen and MediaDetailScreen. You can post new reviews, and they will show
on the MediaDetailScreen for the piece of media. I even went as far as to start parsing the createdAt string, from the reviews, 
to get the number of days since the review.

**What I'm blocked on, if anything:**
Nothing for week 1.

---

## One Thing I Understood More Deeply


Passing the onRatingChange handler to the composable was a real "I'm getting some hang of this" moment for me. I believe
I had encountered some similar-ish situation, in the prior weeks, where I got stumped trying to figure out how to get a 
value from an externally defined child composable, back to the parent composable. I had googled stuff at the time, and saw
examples of passing a handler function, but it didn't click. Tonight, however, I didn't even need to look at a doc. Even knew
to use 'it' to grab the parameter. Felt good.

---

## One Thing I'm Still Confused About

Honestly, there isn't anything that is confusing me from tonight.

---

## Anything Else *(optional)*

I put in the extra effort to get the GET reviews endpoint working and wired into the MediaDetailScreen, a couple of weeks
ago, when it was an optimistic stretch goal. And it was very satisfying tonight, after I implemented the POST reviews endpoint, 
to return to the MediaDetailScreen and discover that it was already showing the review I had just made.

---

## Rubric

*You don't need to self-assess — this is here so you know what I'm looking at.*

| Section | Points | Full Credit | Half Credit | No Credit |
|:---|:---:|:---|:---|:---|
| **Reflection** | 10 | Concrete progress report (what's wired, what's not) plus specific, honest "Understood More Deeply" and "Still Confused" sections. | Present but vague — "I worked on my feature" with no specifics on what's actually working. | Missing or one-word answers. |
| **Code Review** | 10 | Specific observation about the code with explanation of why it matters (or a substantive positive comment). Link to review present and verified. | A question or comment that shows you read the code, but lacks explanation. | "Looks good!" or equivalent. Missing link. Review not found on GitHub. |
| **Total** | **20** | | | |

**A note on the code review score:** I check that the review actually exists on GitHub before grading. The written summary here and the GitHub comment should match.
