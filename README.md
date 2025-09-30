# LazyColumn with Sticky Headers (Compose)

**Goal**
- Build a contact list grouped **alphabetically**.
- Use `stickyHeader` to keep the current letter visible while scrolling.
- Provide **50+** contacts (sample data is fine).
- Add a **“Scroll to Top” FAB** that appears only after passing item **10**.
- Use `animateScrollToItem()` with **coroutines**.

## How it works
- Contacts are generated (≥100), sorted, and grouped by first letter.
- `LazyColumn` renders each group with `stickyHeader { Header(letter) }` followed by items.
- FAB visibility: `derivedStateOf { listState.firstVisibleItemIndex > 10 }`.
- On FAB tap: `listState.animateScrollToItem(0)` inside `rememberCoroutineScope().launch { ... }`.
