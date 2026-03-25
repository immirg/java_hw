package homework4.task4;

import java.util.UUID;

public class Main {
    public static void main(String[] args) {
        ZooClub zooClub = new ZooClub();
        Person person1 = Person.builder()
                .id(UUID.randomUUID())
                .surname("Smith")
                .name("John")
                .build();
        Pet pet1 = Pet.builder()
                .id(UUID.randomUUID())
                .nickname("Buddy")
                .typeOfAnimal("cat")
                .gender(Gender.MALE)
                .breed("street")
                .build();
        zooClub.addPerson(person1).addPetToPerson(person1, pet1);
        System.out.println(zooClub);

        Person person2 = Person.builder()
                .id(UUID.randomUUID())
                .surname("Smith")
                .name("John")
                .build();
        Pet pet2 = Pet.builder()
                .id(UUID.randomUUID())
                .nickname("Daisy")
                .typeOfAnimal("dog")
                .gender(Gender.FEMALE)
                .breed("shepherd")
                .build();
        Pet pet3 = Pet.builder()
                .id(UUID.randomUUID())
                .nickname("Buddy")
                .typeOfAnimal("cat")
                .gender(Gender.FEMALE)
                .breed("siamese")
                .build();
        zooClub.addPerson(person2)
                .addPetToPerson(person2, pet2)
                .addPetToPerson(person2, pet3);

        Person person3 = Person.builder()
                .id(UUID.randomUUID())
                .surname("Brown")
                .name("Oscar")
                .build();
        Pet pet4 = Pet.builder()
                .id(UUID.randomUUID())
                .nickname("Jacques")
                .typeOfAnimal("parrot")
                .gender(Gender.MALE)
                .breed("cockatiel")
                .build();
        zooClub.addPerson(person3).addPetToPerson(person3, pet4);
        System.out.println(zooClub);

        zooClub.removePetFromPerson(person3, pet4);
        System.out.println(zooClub);

        zooClub.removePersonFromClub(person3);
        System.out.println(zooClub);

        zooClub.removePetFromAllPersons("dog");
        System.out.println(zooClub);
    }
}
