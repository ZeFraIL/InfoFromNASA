package zeev.fraiman.infofromnasa;

import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.select.Elements;

import java.io.IOException;

public class ApodParser {

    public static ApodData parse(String url) throws IOException {
        Document doc = Jsoup.connect(url).get();

        // Title is usually inside <b>
        String title = "No Title";
        Elements bTags = doc.select("b");
        if (!bTags.isEmpty()) {
            title = bTags.first().text().trim();
        }

        // Image or Video
        String mediaUrl = null;
        boolean isVideo = false;

        Element img = doc.select("img").first();
        if (img != null) {
            mediaUrl = "https://apod.nasa.gov/apod/" + img.attr("src");
        } else {
            Element iframe = doc.select("iframe").first();
            if (iframe != null) {
                mediaUrl = iframe.attr("src");
                isVideo = true;
            }
        }

        // Explanation: text after "Explanation:"
        String fullText = doc.text();
        String explanation = "";
        int startIndex = fullText.indexOf("Explanation:");
        if (startIndex != -1) {
            explanation = fullText.substring(startIndex + "Explanation:".length()).trim();
            // Try to cut off the bottom links
            int endIndex = explanation.indexOf(" Tomorrow's picture:");
            if (endIndex != -1) {
                explanation = explanation.substring(0, endIndex).trim();
            }
        }

        return new ApodData(title, mediaUrl, explanation, isVideo);
    }
}
