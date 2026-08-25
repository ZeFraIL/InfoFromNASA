# MyDbHelper.java

## Purpose
`MyDbHelper` acts as the app's personal filing cabinet. It manages a local database on the phone where user-selected favorite pictures are stored permanently.

## Key Technical Terms
| Term | Explanation |
| :--- | :--- |
| **SQLite** | A standard database system built into Android for storing data in tables (like a spreadsheet). |
| **Cursor** | A tool used to "point" at and read rows of data from a database query. |
| **ContentValues** | A container used to bundle data together before inserting it into a database table. |
| **SQL** | Structured Query Language – the language used to talk to the database (e.g., "SELECT", "INSERT"). |

## Main Methods
| Method | Function |
| :--- | :--- |
| `onCreate()` | Creates the "favorites" table the very first time the app is run. |
| `addFavorite(data)` | Inserts a new APOD entry into the database. |
| `getAllFavorites()` | Reads everything from the database and returns it as a list. |
| `isFavorite(title)` | Checks if a specific item is already saved. |
| `deleteAllFavorites()` | Wipes the entire list clean. |

## Suggestions for Improvement
1. **Room Library**: Google recommends using the **Room Persistence Library** instead of raw SQLite. It is much easier to use, safer, and requires less code.
2. **Background Thread**: Ensure that database operations are always done in a background thread to avoid freezing the UI.
3. **ID vs Title**: Using the `title` to check for favorites might fail if two different pictures have the same title. It is better to use a unique date or ID.
