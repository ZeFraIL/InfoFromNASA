# 📱 Android Application Documentation (LEVEL 10/10)
________________________________________
🧾 General Information
**Project Name:**
NASA APOD (Astronomy Picture of the Day)
**Author(s):**
Zeev Fraiman & AI Assistant
**Date:**
August 25, 2026
**Language:**
Java
**Development Environment:**
Android Studio
**Android Version (minSdk / targetSdk):**
28 / 37
________________________________________
🎯 Project Goal
• The application provides a user-friendly way to browse NASA's "Astronomy Picture of the Day" archive.
• It makes educational astronomical content more accessible on mobile devices.
• Target Audience: Students, astronomy enthusiasts, and lifelong learners.
________________________________________
📌 Application Requirements
**Functional Requirements**
• User can pick a date using a calendar.
• App fetches and displays the image/video, title, and explanation from NASA APOD website.
• User can watch video content in an external player/browser.
• User can save favorite entries to a local database.
• User can view and clear a list of favorites.
• Splash screen on startup.
**Non-functional Requirements**
• Performance: Network requests and DB operations are performed in background threads to keep UI responsive.
• Usability: Simple navigation with a Toolbar menu and intuitive date selection.
• Reliability: Error handling for network issues and missing data.
________________________________________
🧠 General Architecture
• **Approach:**
– MVC (Model-View-Controller) / Basic Layered Architecture.
• **Why chosen:**
– It is straightforward for educational purposes, clearly separating UI, Data Parsing, and Persistence.
• **Main System Components:**
– UI Layer (Activities & XML Layouts)
– Data Layer (ApodParser for network, MyDbHelper for SQLite)
– Domain Layer (ApodData model)
________________________________________
🧩 UML Diagram
[SplashActivity] -> [MainActivity]
[MainActivity] -> [ApodParser] (via Executor)
[MainActivity] -> [MyDbHelper] (SQLite)
[MainActivity] -> [AboutActivity]
[MainActivity] -> [FavoritesActivity]
[FavoritesActivity] -> [FavoritesAdapter] -> [MyDbHelper]
________________________________________
**Explanation:**
- Packages/Classes are separated by responsibility (Parsing, UI, Database).
- Helps scaling by allowing independent modification of the database schema or parsing logic without breaking the UI.
________________________________________
🧩 Detailed Class Description
📌 **Class: MainActivity**
**Role:**
The main entry point and UI controller for the application.
**Responsibility:**
Managing user interactions, triggering data loads, and updating the UI.
**Main Methods:**
- `onCreate()` — Initializes views, toolbar, and sets up click listeners.
- `showDatePicker()` — Handles date selection with min/max constraints.
- `loadApod()` — Triggers background parsing of NASA website.
- `updateUI()` — Displays fetched data using Glide for images.
- `saveToFavorites()` — Persists data to the local DB.
**Interaction with other classes:**
Uses `ApodParser` for data, `MyDbHelper` for storage, and starts other Activities via Intents.

📌 **Class: SplashActivity**
**Role:**
Entry point / Launch screen.
**Responsibility:**
Displays branding for 3.5 seconds before transitioning to MainActivity.

📌 **Class: MyDbHelper (Data Layer)**
**Role:**
Manages the local SQLite database.
**Responsibility:**
Creating the table, inserting favorites, querying all records, and checking for duplicates.

📌 **Class: ApodParser**
**Role:**
Data extractor.
**Responsibility:**
Connects to NASA's URL and parses HTML using Jsoup to extract APOD content.
________________________________________
🔄 Application Workflow
1. User starts app -> Splash screen displays.
2. User picks a date in MainActivity.
3. App fetches HTML in background, parses it, and displays title/image/text.
4. User clicks "Save" -> Data is stored in SQLite.
5. User navigates to Favorites -> Data is loaded from SQLite and displayed in a list.
________________________________________
🎨 UI/UX Analysis
• Interface is clean and focused on content.
• Principles used:
– Simplicity: Single-purpose buttons.
– Logic: Chronological flow (Splash -> Main -> Favorites).
– Accessibility: High contrast (white text on dark toolbar), clear error messages.
• Improvements: Material 3 transitions, dark mode support.
________________________________________
⚙️ Thread Management
• **Used:**
– `ExecutorService` (SingleThreadExecutor) for background tasks.
– `Handler` (MainLooper) for UI updates.
• **Why:** 
– Simple and effective for sequential background tasks in Java without the complexity of RxJava or Coroutines.
• **Prevention:**
– ANR: Network and DB calls are strictly off-main-thread.
– Memory Leaks: Using `Handler(Looper.getMainLooper())` and standard lifecycle-aware practices.
________________________________________
💾 Data Management
• **Storage:** Local SQLite Database (`nasa_favorites.db`).
• **Why:** 
– Offers structured storage, fast querying, and persistence across app restarts.
• **Ensurance:**
– Integrity: SQL primary keys and "isFavorite" checks prevent duplicates.
– Correctness: Using `ContentValues` for safe inserts.
________________________________________
🌐 Network Communication
• Requests performed via `Jsoup.connect()`.
• Error handling: `try-catch` blocks for `IOException`.
• No internet: User is notified via `Toast` if connection fails.
________________________________________
🔐 Security (Base Level)
• Sensitive data: No user personal data is collected.
• Protection: Database is private to the application.
________________________________________
🧪 Testing
• **Unit Tests:** Can be added for URL formatting and date validation logic.
• **UI Tests:** Manual verification of navigation and loading states.
________________________________________
🐞 Error Handling
• Network 404/500: Handled via Toast messages.
• Invalid Dates: Prevented by setting Min/Max dates on DatePicker.
________________________________________
⚡ Performance
• Image Caching: Handled automatically by the Glide library.
• UI Responsiveness: Main thread is never blocked by heavy operations.
________________________________________
🚀 Extension Possibilities
• Search functionality.
• Sharing APOD content via social media.
• Daily notifications when a new image is available.
