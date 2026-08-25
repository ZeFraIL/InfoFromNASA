# FavoritesActivity.java

## Purpose
The `FavoritesActivity` manages and displays the list of APOD entries that the user has saved. It provides options to view details of a saved item or clear all items from the database.

## Key Technical Terms
| Term | Explanation |
| :--- | :--- |
| **RecyclerView** | A flexible way to display a long list of items efficiently by reusing views as they scroll off-screen. |
| **Adapter** | A "bridge" that takes data (like the favorites list) and formats it to be shown in the RecyclerView. |
| **AlertDialog** | A small window that pops up to ask the user a question or show important info. |
| **Toolbar** | The bar at the top of the screen that can contain a title and menu actions. |

## Main Methods
| Method | Function |
| :--- | :--- |
| `onCreate()` | Sets up the toolbar and the scrolling list (RecyclerView). |
| `loadFavorites()` | Retrieves the list from the database and gives it to the adapter. |
| `onOptionsItemSelected()` | Handles clicks on the menu, such as "Clear All" or "About". |

## Suggestions for Improvement
1. **DiffUtil**: Instead of refreshing the whole list, use **DiffUtil** to only update items that actually changed. This is much faster.
2. **Empty State**: Show a friendly message (like "No favorites yet") when the list is empty, so the user doesn't just see a blank screen.
3. **Swipe-to-Delete**: Add a feature where users can swipe an item to the side to delete it individually.
