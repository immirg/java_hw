package homework4.task4;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

import java.util.UUID;

@Data
@Builder
@AllArgsConstructor
public class Pet {
    private UUID id;
    private String nickname;
    private String typeOfAnimal;
    private String breed;
    private Gender gender;
}
