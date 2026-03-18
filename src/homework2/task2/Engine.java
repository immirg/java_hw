package homework2.task2;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class Engine {
    private int power;
    private EnginType type;
    private int cylinders;

    @Override
    public String toString() {
        return "Engine{" +
                "power=" + power +
                ", type='" + type + '\'' +
                ", cylinders=" + cylinders +
                '}';
    }
}
