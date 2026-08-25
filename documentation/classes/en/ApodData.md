# ApodData.java

## Purpose
`ApodData` is a simple data container (often called a "Model"). It holds the information about a single NASA picture, such as its title, image URL, and explanation.

## Key Technical Terms
| Term | Explanation |
| :--- | :--- |
| **Data Class / Model** | A class designed primarily to store data without complex logic. |
| **Boolean** | A simple type that can only be `true` or `false` (used here to check if it's a video). |

## Main Fields
| Field | Function |
| :--- | :--- |
| `title` | The name of the astronomical picture. |
| `imageUrl` | The internet address where the picture or video is located. |
| `explanation` | A paragraph explaining the science behind the image. |
| `isVideo` | A check to see if we should show a picture or open a video player. |

## Suggestions for Improvement
1. **Encapsulation**: Make the fields `private` and use `getters` and `setters`. This is a standard Java practice to protect data.
2. **Parcelable**: If you want to send this object between screens easily, implement the `Parcelable` interface.
3. **Kotlin Migration**: In Kotlin, this would be a single line: `data class ApodData(...)`. It's much cleaner.
