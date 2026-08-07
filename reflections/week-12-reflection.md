# Week 12 Reflection — Bonus Feature Sprint (Week 2 of 2, Final)

*Second and last week of bonus feature work. Week 13 has no build time — this is the last chance to get your feature demo-ready before Week 14. This template replaces the standard weekly reflection, same as last week.*

**Name:** Ryan Burke
**Date:** 8/6/2026
**My assigned bonus feature:** *(Write Review)*

---

## Commits This Week

**Link:**https://github.com/oppenrhymer/media-tracker-android/pull/12/changes/e76c35964ff6f92538e1c7ee626eb73da79a0e96

---

## Code Review

**Reviewed:** *Mai Moua*
**Link to my review:**https://github.com/mmoua02/media-tracker-android/pull/12#discussion_r3733030558
https://github.com/mmoua02/media-tracker-android/pull/12#discussion_r3733055636
https://github.com/mmoua02/media-tracker-android/pull/12#discussion_r3733067786
### What I Looked At

Mai was adding a Quotes bonus feature. So I looked at the various classes involved including her model class Quote.kt, her api class QuoteApiService/QuoteApiRepository
and her QuoteListScreen and viewModel.
### What I Noticed
I noticed that she was using a @SerialName annotation in her Quote class. Was confused as to why, but I believe I had to do something similar to get LibraryItem's
LibraryStatus enum to work, e.g. add "want_to" so it would deserialize correctly.
I noticed that in her repository class for making the quote api calls, if the request was not successful, an HttpRequestException would be explicityl thrown.
I also noticed that there is no attempt to catch that exception, either, which could prompt unexpected behavior.

### Comments I Left
I referenced her use of the @SerialName annotation, in case it was an oversight.

I also pointed out the (potentiall) unhandled exception. It might be something that is handled somewhere that I missed, but just in case, it might be something
overlooked.

---

## Bonus Feature — Final Status



**What works end-to-end, right now:**
Everything from the assignment except for editing reviews. The api for it is written, but I am not sure how to implement it (whether to create a new
screen or a dialog, or something).

**Tests written for this feature:**
None.

**Known gaps or rough edges going into demos:**
Programmer art. It doesn't look great. I haven't fine-tuned some of the button sizes (on the edit/delete review button for self-reviews yet)
---

## One Thing I Understood More Deeply

I knew this already, but it is better to plan out stuff ahead of time instead of just jumping in. I was trying to figure out a way of showing the user's
review first in the list of reviews (part of the assignment); so, naturally I needed to know if the user had a review in the list of reviews returned from the api
call. In the MediaDetailScreen.kt, I checked the list and determined if the user had a review in there, then grabbed that index to display first. Then I 
remembered that another requirement of the feature was to hide the Write Review text button if the user had already reviewed. Ultimately, it made more sense
to do the check in the ViewModel, where both parts of the frontend could be notified; thus, I had to refactor and burned more time doing it than I would have liked.

---

## One Thing I'm Still Confused About

I tried writing a unit test to test my StarRating composable, but a) it didn't like that it wasn't public b) I couldn't get it to work after googling and trying to use
_composeTestRule_. 

---

## Anything Else *(optional)*

I wish the assigment's gradeable objectives were more clear. For instance, there is a Requirements seciont and Week 1/Week 2 Target sections. Week 2
mentions a unit test, but Requirements does not. I am not sure what is expected of me.

---

## Rubric

*You don't need to self-assess — this is here so you know what I'm looking at.*

| Section | Points | Full Credit | Half Credit | No Credit |
|:---|:---:|:---|:---|:---|
| **Reflection** | 10 | Honest final-status report — what works end-to-end, what's rough, what's tested — plus a specific, genuine "Understood More Deeply" that reflects on the sprint as a whole, not just this week. | Present but vague, or only reports on this week rather than the feature's overall state. | Missing or one-word answers. |
| **Code Review** | 10 | Specific observation about the code with explanation of why it matters (or a substantive positive comment). Link to review present and verified. | A question or comment that shows you read the code, but lacks explanation. | "Looks good!" or equivalent. Missing link. Review not found on GitHub. |
| **Total** | **20** | | | |

**A note on the code review score:** same as every other week — I check the link before grading.
