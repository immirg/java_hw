package homework4.task3;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

import java.util.UUID;

@Data
@Builder
public class User implements Comparable<User> {
    private UUID id;
    private String name;
    private String surname;
    private String email;
    private int age;
    private Gender gender;
    private Skills[] skills;
    private Car car;

    @Override
    public int compareTo(User u) {
        int result = Integer.compare(this.skills.length, u.skills.length);
        if (result == 0) {
            return this.id.compareTo(u.id);
        }
        return result;
    }
}
