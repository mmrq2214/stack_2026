import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Post {

    private String url;
    private LocalDateTime fecha;

    public Post(String url) {
        this.url = url;
        fecha= LocalDateTime.now();
    }

    @Override
    public String toString() {
        return "Post{" +
                "url='" + url + '\'' +"\n"+
                ", fecha=" + fecha.format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss"));
    }
}
