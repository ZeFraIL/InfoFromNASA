package zeev.fraiman.infofromnasa;

public class ApodData {
    public String title;
    public String imageUrl;
    public String explanation;
    public boolean isVideo;

    public ApodData(String title, String imageUrl, String explanation, boolean isVideo) {
        this.title = title;
        this.imageUrl = imageUrl;
        this.explanation = explanation;
        this.isVideo = isVideo;
    }
}
