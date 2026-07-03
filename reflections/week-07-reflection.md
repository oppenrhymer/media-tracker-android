# Week 2 Reflection

**Name:** Ryan Burke
**Date:** 07/2/2026

---

## Commits This Week


**Link:** https://github.com/oppenrhymer/media-tracker-android/pull/8/changes/6633be8282e5bb526900121ed3a1bad0dd75917d
https://github.com/oppenrhymer/media-tracker-android/pull/8/changes/d595baf5b10ebbaa215bcf7005f4c57c2cc25873

---

## Code Review


**Reviewed:** Mai Moua
**Link to my review:**https://github.com/mmoua02/media-tracker-android/pull/8#discussion_r3517102850



### What I Looked At

The only file I checked on this week was MediaDetailScreen.kt. Our task was to implement the UI part of it, and
that file is where the action is.



### What I Noticed

I noticed that she is doing dynamic stars for the rating and is even implementing empty stars. 

I noticed that she was hardcoding values for the Media object, throughout the screen.

I noticed that she was still using, in a few places, explicit FontWeights, instead of calling the 
MaterialTheme.typography references.

 

### Comments I Left
I praised her implementation of the dynamic star rating, because it was more elegantly written than mine.

I offered her advice to use an actual Media object, instead of hard-coded strings because it will make the transition to
using real medial data from the backend easier.

I also reminded her to use the MaterialTheme.typography types instead of hard-coding FontWeights.

---

## One Thing I Understood More Deeply

It's a small thing, but I think I am much more comfortable with writing a custom composable. For this week's work,
I needed to hardcode a few fake reviews at the bottom of the MediaDetailScreen. I was able to write up the 
function declaration/params without looking up previous examples. I used a Card() object as the parent, used Columns 
and Rows appropriately to match the wireframe, and managed to get something that approximates the wireframe pretty closely,
without having to look at much prior code... with the exception of... whatever this is *name.firstOrNull()?.toString() ?: "?"*
which I stole to get the first letter of the string for the user avatar.





---

## One Thing I'm Still Confused About


A very specific thing that I am so confused about and cannot figure out, is how to wrap the Surface or Box
or whatever is giving a background to the YEAR/PAGES/GENRE stat grid in the MediaDetailScreen.kt I was to implement.
There are similar objects on the UserProfile, but the way they are implemented there, there is no background color.
I tried many different ways, including Surface and Box, but it resizes the text object to take up the whole screen and landed on coloring the Column parent element; but it won't let me round the corners,
and I don't think this is the most elegant solution to the issue.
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
