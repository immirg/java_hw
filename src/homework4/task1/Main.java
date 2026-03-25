package homework4.task1;

import java.sql.Array;
import java.util.ArrayList;
import java.util.Comparator;

public class Main {
    public static void main(String[] args) {
        ArrayList<User> users = new ArrayList<>();
        users.add(new User(22, "Olivia"));
        users.add(new User(33, "Bill"));
        users.add(new User(19, "Alfie"));
        users.add(new User(27, "Eva"));
        users.add(new User(12, "Williams"));
        System.out.println("Before sorting:                          " + users);

        users.sort(Comparator.comparing(User::getAge));
        System.out.println("Sort by age ascending:                   " + users);

        users.sort(new Comparator<User>() {
            @Override
            public int compare(User u1, User u2) {
                return u2.getAge() - u1.getAge();
            }
        });
        System.out.println("Sort by age in descending order:         " + users);

        users.sort(Comparator.comparing(user -> user.getName().length()));
        System.out.println("Sort by name length in ascending order:  " + users);

        users.sort(new Comparator<User>() {
            @Override
            public int compare(User u1, User u2) {
                return u2.getName().length() - u1.getName().length();
            }
        });
        System.out.println("Sort by name length in descending order: " + users);
    }
}
