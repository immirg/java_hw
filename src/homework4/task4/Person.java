package homework4.task4;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

import java.util.UUID;
@Data
@Builder
@AllArgsConstructor
public class Person {
    private UUID id;
    private String surname;
    private String name;
}
