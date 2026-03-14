import homework1.task1.Posts;
import homework1.task2.Comments;
import homework1.task3.Book;
import homework1.task4.Dog;
import homework1.task5.Car;

import java.util.Arrays;
import java.util.UUID;

public class Main {
    public static void main(String[] args) {
        UUID user1 = UUID.randomUUID();
        UUID user2 = UUID.randomUUID();
        UUID user3 = UUID.randomUUID();
        UUID user4 = UUID.randomUUID();
        UUID user5 = UUID.randomUUID();

        Posts post1 = new Posts(user1, "sunt aut facere 1", "quia et suscipit 1");
        Posts post2 = new Posts(user2, "sunt aut facere 2", "quia et suscipit 2");
        Posts post3 = new Posts(user3, "sunt aut facere 3", "quia et suscipit 3");
        Posts post4 = new Posts(user4, "sunt aut facere 4", "quia et suscipit 4");
        Posts post5 = new Posts(user5, "sunt aut facere 5", "quia et suscipit 5");
        Posts[] posts = new Posts[] {post1, post2, post3, post4, post5};
        for(Posts post : posts) {
            System.out.println(post);
        }
        System.out.println();

        Comments comment1 = new Comments(user1,"labore ex et quam laborum 1", "eliseo1@gardner.com", "laudantium enim quasi est 1");
        Comments comment2 = new Comments(user2,"labore ex et quam laborum 2", "eliseo2@gardner.com", "laudantium enim quasi est 2");
        Comments comment3 = new Comments(user3,"labore ex et quam laborum 3", "eliseo3@gardner.com", "laudantium enim quasi est 3");
        Comments comment4 = new Comments(user4,"labore ex et quam laborum 4", "eliseo4@gardner.com", "laudantium enim quasi est 4");
        Comments comment5 = new Comments(user5,"labore ex et quam laborum 5", "eliseo5@gardner.com", "laudantium enim quasi est 5");
        Comments[] comments = new Comments[] {comment1, comment2, comment3, comment4, comment5};
        for(Comments comment : comments) {
            System.out.println(comment);
        }
        System.out.println();

        Book book1 = new Book("Tom Sawyer book 1", "Mark Twain", "adventure", 100, "en", 12.5);
        Book book2 = new Book("Tom Sawyer book 2", "Mark Twain", "adventure", 100, "en", 12.5);
        Book book3 = new Book("Tom Sawyer book 3", "Mark Twain", "adventure", 100, "en", 12.5);
        Book book4 = new Book("Tom Sawyer book 4", "Mark Twain", "adventure", 100, "en", 12.5);
        Book book5 = new Book("Tom Sawyer book 5", "Mark Twain", "adventure", 100, "en", 12.5);
        Book[] books = new Book[] {book1, book2, book3, book4, book5};
        for(Book book : books) {
            System.out.println(book);
        }
        System.out.println();

        Dog dog1 = new Dog("Tyke 1", 1, "bulldog", "gray");
        Dog dog2 = new Dog("Tyke 2", 1, "bulldog", "gray");
        Dog dog3 = new Dog("Tyke 3", 1, "bulldog", "gray");
        Dog dog4 = new Dog("Tyke 4", 1, "bulldog", "gray");
        Dog dog5 = new Dog("Tyke 5", 1, "bulldog", "gray");
        Dog[] dogs = new Dog[] {dog1, dog2, dog3, dog4, dog5};
        for(Dog dog : dogs) {
            System.out.println(dog);
        }
        System.out.println();

        Car car1 = new Car("Audi 1", 1000, 2020);
        Car car2 = new Car("Audi 2", 1000, 2020);
        Car car3 = new Car("Audi 3", 1000, 2020);
        Car car4 = new Car("Audi 4", 1000, 2020);
        Car car5 = new Car("Audi 5", 1000, 2020);
        Car[] cars = new Car[] {car1, car2, car3, car4, car5};
        System.out.println(Arrays.toString(cars));
    }
}