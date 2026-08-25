# SplashActivity.java

## Purpose
The `SplashActivity` is the first screen shown when the app starts. It displays a "splash screen" (usually a logo or a welcome image) for a short period of time before moving to the main part of the app.

## Key Technical Terms
| Term | Explanation |
| :--- | :--- |
| **Splash Screen** | A temporary screen that appears while the app is loading in the background. |
| **postDelayed** | A method that tells the app to wait for a specific amount of time (in milliseconds) before doing something. |
| **Intent** | An object used to request an action from another app component, like moving from one screen to another. |

## Main Methods
| Method | Function |
| :--- | :--- |
| `onCreate()` | Sets the layout and starts a timer to switch to the `MainActivity`. |
| `finish()` | Closes this activity so the user doesn't go back to the splash screen when pressing the back button. |

## Suggestions for Improvement
1. **Use Official API**: Instead of a manual Activity with a timer, use the **Android 12+ SplashScreen API**. It is faster, more efficient, and follows Android's latest design standards.
2. **Remove Artificial Delay**: Most modern apps avoid "artificial" delays. If the app loads fast, the splash screen should disappear immediately.
