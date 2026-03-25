package homework4.task4;

import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.*;

@Data
@NoArgsConstructor
public class ZooClub {
    private Map<Person, List<Pet>> club = new HashMap<>();

    public ZooClub addPerson(Person person) {
        club.put(person, new ArrayList<>());
        return this;
    }
    public ZooClub addPetToPerson(Person person, Pet pet) {
        if (club.containsKey(person)) {
            club.get(person).add(pet);
        }
        return this;
    }
    public void removePetFromPerson(Person person, Pet pet) {
        if (club.containsKey(person)) {
            club.get(person).remove(pet);
        }
    }
    public void removePersonFromClub(Person person) {
        club.remove(person);
    }
    public void removePetFromAllPersons(String petType) {
        club.forEach((key, value) -> value.removeIf(pet -> pet.getTypeOfAnimal().equals(petType)));
    }

    @Override
    public String toString() {
        return "ZooClub{" + "club=" + club + '}';
    }
}
