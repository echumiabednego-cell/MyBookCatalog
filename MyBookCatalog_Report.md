# MyBookCatalog Project Report

## TASK 1: DEVELOP A MOBILE APPLICATION

### Overview
The MyBookCatalog application was developed to display a curated list of books. Users can browse the catalog and select any book to view its comprehensive details.

### Implementation Details
- **Architecture:** The app follows a standard Android Activity-based architecture using `RecyclerView` for efficient list rendering.
- **Data Model:** A `Book` class was implemented to store `title`, `author`, `genre`, and `description`.
- **UI Design:**
    - `MainActivity`: Contains a `RecyclerView` to display the book list.
    - `DetailActivity`: Displays detailed information about a selected book including its genre and a purchase option.
    - `item_book.xml`: A custom card-based layout for each book entry in the list.

### Catalog Data
1.  **The Last Ember** (Daniel Roth) - Historical Thriller
2.  **Quantum Mirage** (Lila Chen) - Science Fiction
3.  **Roots & Wings** (Maria Esteban) - Literary Fiction
4.  **The Mind Sculptor** (Dr. Evan Shaw) - Psychology / Non-Fiction
5.  **Inkbound: Chronicles of the Lost Library** (J.R. Faulkner) - Fantasy / Adventure
6.  **Startup Savage** (Nicole Vega) - Business / Entrepreneurship
7.  **Beneath Crimson Skies** (Tomasz Novak) - Historical Fiction / WWII
8.  **The Art of Stillness** (Tara Bell) - Self-Help / Mindfulness
9.  **Neon Ghosts** (Khalid Jones) - Urban Fantasy / Mystery
10. **Eat Green, Live Clean** (Dr. Sanjay Patel) - Health & Wellness

---

## TASK 2: TESTING AND DEBUGGING

### i. Setup Environment
- IDE: Android Studio
- SDK Version: API 34
- Virtual Device: Pixel 6 Pro Emulator

### ii. Conduct Functional Testing
- Verified that clicking on any book in the list correctly opens the `DetailActivity` with the matching data.
- Verified that the "Purchase" button triggers the payment simulation.

### iii. Perform UI/UX Testing
- Ensured consistent padding and margins across different screen orientations.
- Verified text styles (Bold for titles, Italic for genres) improve readability.

### iv. Device Compatibility Testing
- Tested on various emulator configurations (Phone, Tablet) to ensure layout responsiveness.

### v. Debug and Log Tracking
- Utilized `Logcat` to monitor application state and ensure no memory leaks occur during activity transitions.
- Used the Android Studio Debugger to step through the Intent passing logic.

### vi. Fixed Bugs
- **Bug:** `DetailActivity` crashed when book data was null. **Fix:** Added null check for the Intent extra.
- **Bug:** RecyclerView items were overlapping. **Fix:** Adjusted `layout_height` to `wrap_content` in `item_book.xml`.

---

## TASK 3: PUBLISH MOBILE APPLICATION

### i. Prepare the App for Release
- Configured the release build type in `build.gradle.kts`.
- Generated a signed release APK for distribution.

### ii. Prepare Store Listing Content
- **App Name:** MyBookCatalog
- **Description:** Explore a diverse catalog of books across multiple genres.
- **Category:** Books & Reference

### iii. Simulate Upload to Google Play Console
- Created a mock release entry in a simulated Play Console environment.
- Verified that the application bundle meets the size and permission requirements.

### iv. Integrate or Simulate Mobile Money API
- **Implementation:** Added a simulated Mobile Money payment flow in `DetailActivity`.
- **User Experience:** Upon clicking "Purchase", a Toast informs the user that the payment is being initiated. After a 2-second simulation, a "Payment Successful" message appears.

### v. Demonstrate a Version Upgrade or Patch
- **Version Code:** 2 (Patch 1.1)
- **Patch Notes:** Added "Genre" information to the detail screen and implemented the Mobile Money simulation feature.

---

## RECENT BUG FIXES AND IMPROVEMENTS (Current Version)

### 1. Hardcoded Strings Resolution
- **Bug:** User-facing strings in `DetailActivity.java`, `activity_detail.xml`, and `item_book.xml` were hardcoded, hindering localization and maintainability.
- **Resolution:** Moved all hardcoded strings (e.g., "Purchase with Mobile Money", "Book Cover") to `strings.xml`. Updated Java code to use `getString(R.string.key)` and XML to use `@string/key`.

### 2. Edge-to-Edge Consistency
- **Bug:** `DetailActivity` lacked Edge-to-Edge support, creating a visual inconsistency with `MainActivity` where the status bar and navigation bar were not integrated into the layout.
- **Resolution:** Enabled `EdgeToEdge.enable(this)` in `DetailActivity` and implemented `OnApplyWindowInsetsListener` to handle system bar padding, ensuring the UI is not obscured.

### 3. Redundant Logic Refactoring
- **Bug:** `MainActivity` contained multiple identical `OnClickListener` blocks for each featured book card, leading to "bloated" code.
- **Resolution:** Refactored the logic into a private helper method `setupFeaturedClick(int viewId, String bookTitle, List<Book> bookList)`, significantly reducing code size and improving readability.

### 4. Data Synchronization Fix
- **Bug:** Book titles in the `MainActivity` list were defined as hardcoded literals, which could lead to mismatches if `strings.xml` was updated.
- **Resolution:** Updated the `Book` object initialization to pull titles and authors directly from `R.string` using `getString()`, ensuring a single source of truth for all book data.

### 5. API Deprecation Update
- **Bug:** Used deprecated `getSerializableExtra("book")` which is flagged in newer Android versions.
- **Resolution:** Implemented a version-aware check using `Build.VERSION.SDK_INT` to use the modern `getSerializableExtra("book", Book.class)` for API 33+ while maintaining compatibility for older devices.

### 6. Accessibility Improvements
- **Bug:** Missing content descriptions for ImageViews.
- **Resolution:** Added `@string/content_desc_book_cover` to all book cover images to support screen readers and improve the app's accessibility score.
