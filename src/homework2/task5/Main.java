package homework2.task5;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        Post post1 = new Post(1, 1, "sunt aut facere repellat", "quia et suscipitnsuscipit");
        Post post2 = new Post(1, 2, "qui est esse", "est rerum tempore");
        Post post3 = new Post(1, 3, "ea molestias quasi", "et iusto sed");
        Post post4 = new Post(1, 4, "eum et est occaecati", "ullam et saepe reiciendis");
        Post post5 = new Post(1, 5, "nesciunt quas odio", "repudiandae veniam quaerat");
        List<Post> posts = new ArrayList<>();
        posts.add(post1);
        posts.add(post2);
        posts.add(post3);
        posts.add(post4);
        posts.add(post5);

        Comment comment1 = new Comment(1, 1, "id labore ex", "Eliseo@gardner.biz", "laudantium enim quasi");
        Comment comment2 = new Comment(1, 2, "quo vero reiciendis", "Jayne_Kuhic@sydney.com", "est natus enim nihil");
        Comment comment3 = new Comment(1, 3, "odio adipisci", "Nikita@garfield.biz", "quia molestiae");
        Comment comment4 = new Comment(1, 4, "alias odio sit", "Lew@alysha.tv", "non et atque occaecati");
        Comment comment5 = new Comment(1, 5, "vero eaque", "Hayden@althea.biz", "harum non quasi");
        Comment comment6 = new Comment(2, 6, "repellat consequatur", "Dallas@ole.me", "maiores sed dolores");
        Comment comment7 = new Comment(3, 7, "fugit labore quia", "Veronica_Goodwin@timmothy.net", "ut dolorum");
        Comment comment8 = new Comment(4, 8, "molestias expedita iste", "Mariana_Orn@preston.org", "qui ipsa animi");
        List<Comment> comments = new ArrayList<>();
        comments.add(comment1);
        comments.add(comment2);
        comments.add(comment3);
        comments.add(comment4);
        comments.add(comment5);
        comments.add(comment6);
        comments.add(comment7);
        comments.add(comment8);

        for (Post post : posts) {
            for (Comment comment : comments) {
                if (post.getId() == comment.getPostId()) {
                    post.addComments(comment);
                }
            }
            System.out.println(post);
        }
    }
}
