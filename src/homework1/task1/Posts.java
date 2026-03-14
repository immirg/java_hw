package homework1.task1;
import java.util.UUID;

public class Posts {
    private UUID userId;
    private String title;
    private String body;
    public Posts() {
    }
    public Posts(UUID userId, String title, String body) {
        this.userId = userId;
        this.title = title;
        this.body = body;
    }
    public void setUserId(UUID userId) {
        this.userId = userId;
    }
    public void setTitle(String title) {
        this.title = title;
    }
    public void setBody(String body) {
        this.body = body;
    }
    public UUID getUserId() {
        return userId;
    }
    public String getTitle() {
        return title;
    }
    public String getBody() {
        return body;
    }

    @Override
    public String toString() {
        return "Posts{" + "userId='" + userId + ", title='" + title + ", body='" + body + '}';
    }
}
