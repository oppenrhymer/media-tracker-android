# Extra Credit Reflection — Design Alignment

*See `extra-credit-design-alignment.md` for submission requirements and the full assignment description.*

**Name:** Ryan Burke	
**Date:** 7/2/26

---

## The Audit

*Before touching any code, compare your running app to the wireframes screen by screen. List what you found — be specific about which screen, which component, and what was different. "The colors were off" is not specific. "The active chip on the Search screen was using amber instead of primary container (#E0E0FF)" is specific.*

*List at least five concrete differences you found:*

1. login screen: text fields have a smaller margin to the edge of device than wireframes
2. login screen: title text primary (0xFF4F46E5) instead of using instead of the wireframe's on-surface (#0F172A)
3. library screen: the status badge SuggestionChips aren't specifying border radii, while the wireframe Chips have rounded corners (per devtools, 999px)
4. library screen: the SingeChoiceSegmentedButtonRow, with the statuses, has a background color of 0xFFFEF3C7, while the wireframe has #E0E0FF.
5. bottom nav: selected item has a background color of 0xFFFEF3C7, while the wireframe uses #E0E0FF

---

## What You Changed
*Walk through the changes you made. For each area of the design system, describe what the code looked like before and what you changed it to. Reference specific files and Composables.*

I started with the Color.kt file, since most of the work for the later steps relied upon gettign that part right. I took the hex colors from the color palette on the wireframe guide, and put them into the correct existing color type (e.g. OnPrimary, OnSurfaceVariant). I next had to add new, non-existing colors (the WantTo, InProgress, Finished and their variants) to the file. After updating/adding colors, I went through the rest of the source files to make sure that there were no hardcoded Color.SOMETHING references and only MaterialTheme.colorScheme refs (e.g. MaterialTheme.colorScheme.primary).

Similarly, in the Type.kt file I updated the fontWeights for titleLarge and labelSmall to conform to the assignment spec. I did have to consult the Compose docs to make sure the weight numbers matched the types I was using (e.g. FontWeight.Bold or FontWeight.SemiBold).

To fix the buttons, most of them were using default colors and rounded corners (with the exception of the button I had written for the RegisterScreen.kt). I had to add the appropriate colors and RoungdedCorner dps to all of them, in various files throughout.

For the text fields in the RegisterScreen.kt and LoginScreen.kt, I had to change the focusedBorderColors and the RoundedCorners to fit the spec's 8dp. The SearchScreen.kt and SearchResultScreen.kt's search fields also needed to be changed to the ovular "pill-shaped" 28dp.

The FilterChip in MediaTypeFilterChip (a composable in SearchComponents.kt) needed to have its corners rounded and colors changed to fit spec (both required adding parameters to its constructor). 

The status badges in the LibraryScreen.kt's LibraryItemCard, needed to change color based on the content of the badges. More on this below, but I ended up having to put in some logic to make it select the appropriate color for the status (e.g. Want To, Finished).

LibraryScreen.kt's LibraryItemCard also needed to have the elevation changed on its Card constructor. I also had to do this in the MediaResultsCard, a composable in SearchComponents.kt.

The BottomNavBar.kt's NavigationBarItems needed to have their colors changed. To do this, I added a colors parameter to the constructor, and added the appropriate colors from the spec.

### Color System

The final version looked fairly similar to the before, just with some of the existing colors having to be updated (e.g. primary from 0xFF4F46E5 to 0xFF6366F1) and adding the new colors (WantTo, Finished, InProgress, etc...). I did not have to do anything for the existing colors to be wired into MaterialTheme, but I could not figure out in time, without using code I did not understand, how to wire in the new colors (WantTo, Finished, InProgres...). 

### Typography

Weights were not hardcoded. In Type.kt, I had to only change two of the weights: titleLarge.fontWeight from SemiBold to Bold, and labelSmall.fontWeight from Medium to SemiBold. 

### Buttons

I could not find any Tonal buttons in the existing code, so I did not have to change those. But the Outlined and Filled varieties had instances all throughout. The SettingsScreen.kt for example had an OutlinedButton, where I had to add both the rounded corners and the correct colors from MaterialTheme.colorScheme. Similarly, for the filled buttons on the LoginScreen and the RegisterScreen, I had to adjust the colors and corner shape to fit spec.

### Text Fields

On the LoginScreen and the RegisterScreen, the OutlinedTextFields I was using for form entry needed to have both their focusedBorderColors changed, and have rounded corners with the correct dp (8.dp) added to fit spec.

### Other Components

For the filter chips used in the MediaTypeFilterChips, I had add a new colors parameter to the FilterChip constructor, as well as a shape param (for rounded corners), in order to bring it to spec.
For the MediaResultCard, I had to alter shape (RoundedCorners were off; changed dp from 8 to 12) and elevation (from 1 to 2dp).
For the bottom nav, I had to add a colors param, and add the correct MaterialTheme.colorScheme color for each NavigationBarItemDefaults.colors() param (e.g. selectedIconColor = MaterialTheme.colorScheme.primary). Previously there were no colors declared.
For the status badges, I needed to update to the spec's colors. This one was kind of tricky in LibraryScreen.kt, since the color for the SuggestionChip should change based on the content of the chip (e.g. "Want to", "In progress"). I had to add a when clause to the colors parameter for the SuggestionChip, that would initialize the colors to the correct one based on the int value of the status (item.status.ordinal). Took a bit of debugging, since I've never written a when clause before, but I got it working.
---

## What Was Hard

*Describe the most technically challenging part of this work. Don't write "it was confusing." Explain specifically what confused you, what you tried, and what helped you figure it out. If something in the Jetpack Compose theming system surprised you, describe it.*

The most technically challenging part was making sure the status badges (which are SuggestionChips) would change to the appropriate color based on the content of their status (e.g. Want To, Finished). I was familiar with the when clause from lecture, so I knew I could use it, but it took some trial and error to get it working the way I wanted it to; which was to initialize the colors to the correct color based on the status. 

---

## What You Understand Now

*What do you understand about Jetpack Compose theming — `MaterialTheme`, `colorScheme`, `typography`, component defaults — that you didn't fully grasp before this assignment? Be specific enough that you could explain it to a pod mate who hasn't done this yet.*

That there is a lot of reuse or rather there is a naming scheme throughout a lot of the classes/function names. For instance, when trying to add colors 
to the various types of objects, they seemed to follow the pattern of a parameter called colors, which is set equal to a ObjectTypeDefaults.colors() function call, where the parameters to the colors() function are where you set the colors. SuggestionChipDefaults.suggestionChipColors(), FilterChipDefaults.filterChipColors, NavigationBarItemDefaults.colors, etc... This seems like it would be useful if you are trying to work with an object type you've never used before, but might be able to "guess" your way through without a DOC check.
---

## Self-Assessment

*Look at the rubric (`extra-credit-design-alignment-rubric.md`) and estimate your own score for each section. Be honest — this does not affect your grade, but it shows me whether you read the rubric carefully.*

| Section | Possible | My Estimate |
|:---|:---:|:---:|
| Color System | 13 | 9 |
| Typography | 5 | 5 |
| Component Styling | 15 | 15 |
| Navigation & Cards | 5 | 5 |
| Reflection | 12 | 10 |
| **Total** | **50** | 44 |

*One thing I think I did well:*
Getting the when clause to work for status badge color changes felt like a win, so I'll go with that one.
*One thing I know I left incomplete or could have done better:*
I couldn't figure out how to wire in the extra colors (Want To, Finished, InProgress) into the MediaTheme. I did google it and checked Stack Overflow, and even found some code that would probably work, but I definitely didn't understand it (it was calling coroutines and having @Composable in a variable declaration or something), and wasn't comfortable adding it to the code just to get it finished.