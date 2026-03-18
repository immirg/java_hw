package homework2.task5;

import lombok.Data;

import java.util.ArrayList;
import java.util.List;

@Data
public class Post {
    private int userId;
    private int id;
    private String title;
    private String body;
    private List<Comment> comments = new ArrayList<>();

    public Post(int userId, int id, String title, String body) {
        this.userId = userId;
        this.id = id;
        this.title = title;
        this.body = body;
    }
    public void addComments(Comment comments) {
        this.comments.add(comments);
    }

    @Override
    public String toString() {
        return "Post{" + "userId=" + userId + ", id=" + id + ", title='" + title + ", body='" + body + ". " + comments + '}';
    }
}
