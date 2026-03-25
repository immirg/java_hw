package homework4.task7;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class Car {
    private String brand;
    private int enginePower;
    private Driver driver;
    private double price;
    private int year;

    public Car engineRepair() {
        enginePower = (int) (enginePower * 1.1);
        return this;
    }
}
