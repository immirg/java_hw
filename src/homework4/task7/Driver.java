package homework4.task7;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class Driver {
    private String name;
    private int age;
    private int drivingExperience;

    public Driver improvingQualifications() {
        drivingExperience += 1;
        return this;
    }
}
