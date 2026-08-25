# ApodParser.java

## Purpose
The `ApodParser` is the "translator" of the app. It connects to NASA's website, reads the messy HTML code, and extracts only the important parts like the title and image link.

## Key Technical Terms
| Term | Explanation |
| :--- | :--- |
| **Jsoup** | A Java library used for working with real-world HTML. It provides a very convenient API for extracting data. |
| **Parsing** | The process of analyzing a string of symbols (like HTML code) to extract meaningful information. |
| **DOM (Document Object Model)** | The structure of a web page that Jsoup uses to find specific tags like `<b>` or `<img>`. |

## Main Methods
| Method | Function |
| :--- | :--- |
| `parse(url)` | The main function that downloads the web page and converts it into an `ApodData` object. |

## Suggestions for Improvement
1. **Use an API**: Scraping HTML (parsing websites) is risky because if NASA changes their website design slightly, the app will stop working. Use the official **NASA APOD API** (api.nasa.gov) instead.
2. **Error Handling**: Add more checks to see if the internet connection is working or if the page actually contains what we expect.
3. **Hardcoding**: Avoid hardcoding strings like "Tomorrow's picture" in the code. It makes the app harder to maintain.
