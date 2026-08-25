# MainActivity.java

## Purpose
The `MainActivity` is the central hub of the application. It allows users to pick a specific date to view NASA's "Astronomy Picture of the Day" (APOD). It handles downloading the information, displaying images or videos, and saving favorites to a local database.

## Key Technical Terms
| Term | Explanation |
| :--- | :--- |
| **Activity** | A single screen in an Android app where the user can interact. |
| **Glide** | A popular library used for downloading and showing images from the internet efficiently. |
| **Jsoup** | A tool used to "scrape" or extract data from HTML web pages. |
| **ExecutorService** | A way to run tasks in the "background" so the app doesn't freeze while downloading data. |
| **Handler** | A tool used to send messages or updates back to the main screen (UI thread) from the background. |
| **SQLite** | A small, local database stored on the phone to keep user data. |

## Main Methods
| Method | Function |
| :--- | :--- |
| `onCreate()` | The starting point of the screen where buttons and views are set up. |
| `showDatePicker()` | Opens a calendar dialog for the user to choose a date. |
| `loadApod(url)` | Starts a background process to fetch data from the NASA website. |
| `updateUI(data)` | Takes the downloaded data and puts it into the text fields and image view. |
| `saveToFavorites()` | Saves the current picture's info into the database. |

## Suggestions for Improvement
1. **Modern Threading**: Instead of `ExecutorService` and `Handler`, use **Kotlin Coroutines** or **LiveData** for smoother data flow.
2. **View Binding**: Use **View Binding** instead of `findViewById` to avoid potential errors and make the code cleaner.
3. **Architecture**: Move the logic (like downloading and parsing) into a **ViewModel**. This keeps the screen (Activity) focused only on showing things.
4. **API Usage**: NASA provides a JSON API for APOD. Using it would be much more reliable than parsing HTML with Jsoup.
