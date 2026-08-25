# NASA APOD: Favorites with SQLite

The application now supports saving your favorite cosmic moments locally using a "pure" SQLite database.

## New Features:
1.  **SQLite Storage:** A local database `nasa_favorites.db` stores titles, image URLs, explanations, and content types.
2.  **Save to Favorites:** A new button appears on the main screen after an APOD is successfully loaded.
3.  **Favorites List:** A dedicated screen (`FavoritesActivity`) displays all saved items in a professional `RecyclerView` list with card views.
4.  **Offline-Friendly:** Saved titles and descriptions can be read even without an internet connection.
5.  **Duplicate Prevention:** The app checks the database and won't save the same APOD title twice.

## How to Test:
1.  **Open the App:** Start the app and wait for the Splash screen to finish.
2.  **Pick a Date:** Select a date to load an APOD (e.g., today).
3.  **Save:** Click the "Save to Favorites" button. You should see a "Added to favorites" toast.
4.  **View Favorites:** Open the menu (three dots in the top right) and select "Favorites".
5.  **Explore:** See your saved item in the list. Click on it to see the title and description in a dialog.

## Implementation Details for Education:
- **MyDbHelper:** Demonstrates `SQLiteOpenHelper`, `execSQL`, `insert`, and `query` methods.
- **FavoritesAdapter:** Shows how to bind database data to a `RecyclerView` using a custom `ViewHolder`.
- **Navigation:** Shows how to pass data and navigate between three different activities.
