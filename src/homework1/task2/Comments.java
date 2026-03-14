package homework1.task2;
import java.util.UUID;

public class Comments {
    private UUID postId;
    private UUID id;
    private String name;
    private String email;
    private String body;
    public Comments(){}
    public Comments(UUID id, String name, String email, String body) {
        this.postId = UUID.randomUUID();
        this.id = id;
        this.name = name;
        this.email = email;
        this.body = body;
    }
    public void setPostId() {
        this.postId = UUID.randomUUID();
    }
    public void setId(UUID id) {
        this.id = id;
    }
    public void setName(String name) {
        this.name = name;
    }
    public void setEmail(String email) {
        this.email = email;
    }
    public void setBody(String body) {
        this.body = body;
    }
    public UUID getPostId() {
        return postId;
    }
    public UUID getId() {
        return id;
    }
    public String getName() {
         return name;
    }
    public String getEmail() {
        return email;
    }
    public String getBody() {
        return body;
    }
    @Override
    public String toString() {
        return "Comments{" + "postId=" + postId + ", id=" + id + ", name='" + name + ", email='" + email + ", body='" + body + '}';
    }
}
