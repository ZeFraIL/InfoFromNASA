# Implementation Plan: Favorites with SQLite

This plan covers adding a "Save to Favorites" feature using plain SQLite.

## Proposed Changes

### Database Layer

#### [NEW] [MyDbHelper.java](file:///C:/Users/zeevf/AndroidStudioProjects/InfoFromNASA/app/src/main/java/zeev/fraiman/infofromnasa/MyDbHelper.java)
- Extends `SQLiteOpenHelper`.
- Handles table creation (`favorites` table).
- Methods: `addFavorite(ApodData data)`, `getAllFavorites()`, `isFavorite(String title)`.

---

### UI Layer

#### [MODIFY] [activity_main.xml](file:///C:/Users/zeevf/AndroidStudioProjects/InfoFromNASA/app/src/main/res/layout/activity_main.xml)
- Add "Save to Favorites" button (initially hidden).

#### [MODIFY] [main_menu.xml](file:///C:/Users/zeevf/AndroidStudioProjects/InfoFromNASA/app/src/main/res/menu/main_menu.xml)
- Add "Favorites" menu item.

#### [NEW] [activity_favorites.xml](file:///C:/Users/zeevf/AndroidStudioProjects/InfoFromNASA/app/src/main/res/layout/activity_favorites.xml)
- Layout with a `RecyclerView` to show saved items.

#### [NEW] [item_favorite.xml](file:///C:/Users/zeevf/AndroidStudioProjects/InfoFromNASA/app/src/main/res/layout/item_favorite.xml)
- Layout for a single row in the favorites list (image + title).

---

### Logic Layer

#### [MODIFY] [MainActivity.java](file:///C:/Users/zeevf/AndroidStudioProjects/InfoFromNASA/app/src/main/java/zeev/fraiman/infofromnasa/MainActivity.java)
- Handle "Save to Favorites" button logic.
- Navigate to `FavoritesActivity`.

#### [NEW] [FavoritesActivity.java](file:///C:/Users/zeevf/AndroidStudioProjects/InfoFromNASA/app/src/main/java/zeev/fraiman/infofromnasa/FavoritesActivity.java)
- Activity to display the list of saved items.

#### [NEW] [FavoritesAdapter.java](file:///C:/Users/zeevf/AndroidStudioProjects/InfoFromNASA/app/src/main/java/zeev/fraiman/infofromnasa/FavoritesAdapter.java)
- Adapter for the `RecyclerView`.

#### [MODIFY] [AndroidManifest.xml](file:///C:/Users/zeevf/AndroidStudioProjects/InfoFromNASA/app/src/main/AndroidManifest.xml)
- Register `FavoritesActivity`.

## Verification Plan

### Manual Verification
1. Open the app, wait for splash screen.
2. Pick a date and load an APOD.
3. Click "Save to Favorites".
4. Go to Menu -> Favorites.
5. Verify the item is listed there.
6. Close app, reopen, verify Favorites are still there.
