package homework4.task3;

import java.util.HashSet;
import java.util.TreeSet;
import java.util.UUID;

public class Main {
    public static void main(String[] args) {
        User user1 = User.builder()
                .id(UUID.randomUUID())
                .name("Bill")
                .surname("Smith")
                .email("ex@gm.com")
                .age(53)
                .gender(Gender.MALE)
                .skills(new Skills[]{
                        Skills.builder()
                                .title("java")
                                .exp(10)
                                .build(),
                        Skills.builder()
                                .title("js")
                                .exp(10)
                                .build(),
                        Skills.builder()
                                .title("c++")
                                .exp(10)
                                .build()
                })
                .car(Car.builder()
                        .model("toyota")
                        .year(2021)
                        .power(250)
                        .build())
                .build();

        User user2 = User.builder()
                .id(UUID.randomUUID())
                .name("Liza")
                .surname("Wilson")
                .email("goo@gm.com")
                .age(26)
                .gender(Gender.FEMALE)
                .skills(new Skills[]{
                        Skills.builder()
                                .title("python")
                                .exp(3)
                                .build(),
                        Skills.builder()
                                .title("c#")
                                .exp(5)
                                .build(),
                })
                .car(Car.builder()
                        .model("kia")
                        .year(2024)
                        .power(200)
                        .build())
                .build();

        User user3 = User.builder()
                .id(UUID.randomUUID())
                .name("Bob")
                .surname("Wilson")
                .email("frame@gm.com")
                .age(33)
                .gender(Gender.MALE)
                .skills(new Skills[]{
                        Skills.builder()
                                .title("c")
                                .exp(11)
                                .build(),
                        Skills.builder()
                                .title("go")
                                .exp(6)
                                .build(),
                        Skills.builder()
                                .title("js")
                                .exp(7)
                                .build(),
                        Skills.builder()
                                .title("php")
                                .exp(1)
                                .build(),
                })
                .car(Car.builder()
                        .model("lexus")
                        .year(2015)
                        .power(210)
                        .build())
                .build();

        User user4 = User.builder()
                .id(UUID.randomUUID())
                .name("Alex")
                .surname("Davies")
                .email("dev@gm.com")
                .age(47)
                .gender(Gender.MALE)
                .skills(new Skills[]{
                        Skills.builder()
                                .title("c")
                                .exp(27)
                                .build(),
                })
                .car(Car.builder()
                        .model("mazda")
                        .year(2018)
                        .power(230)
                        .build())
                .build();

        User user5 = User.builder()
                .id(UUID.randomUUID())
                .name("Olha")
                .surname("Brown")
                .email("br@gm.com")
                .age(28)
                .gender(Gender.FEMALE)
                .skills(new Skills[]{
                        Skills.builder()
                                .title("c#")
                                .exp(4)
                                .build(),
                })
                .car(Car.builder()
                        .model("honda")
                        .year(2011)
                        .power(240)
                        .build())
                .build();

        User user6 = User.builder()
                .id(UUID.randomUUID())
                .name("Elen")
                .surname("Green")
                .email("gr@gm.com")
                .age(33)
                .gender(Gender.FEMALE)
                .skills(new Skills[]{
                        Skills.builder()
                                .title("js")
                                .exp(2)
                                .build(),
                        Skills.builder()
                                .title("ts")
                                .exp(2)
                                .build(),
                })
                .car(Car.builder()
                        .model("opel")
                        .year(2013)
                        .power(200)
                        .build())
                .build();

        User user7 = User.builder()
                .id(UUID.randomUUID())
                .name("Siu")
                .surname("Evans")
                .email("eva@gm.com")
                .age(33)
                .gender(Gender.FEMALE)
                .skills(new Skills[]{
                        Skills.builder()
                                .title("brainfuck")
                                .exp(1)
                                .build(),
                })
                .car(Car.builder()
                        .model("reno")
                        .year(2015)
                        .power(220)
                        .build())
                .build();

        User user8 = User.builder()
                .id(UUID.randomUUID())
                .name("David")
                .surname("Taylor")
                .email("tl@gm.com")
                .age(42)
                .gender(Gender.MALE)
                .skills(new Skills[]{
                        Skills.builder()
                                .title("ruby")
                                .exp(1)
                                .build(),
                        Skills.builder()
                                .title("python")
                                .exp(1)
                                .build(),
                })
                .car(Car.builder()
                        .model("lego")
                        .year(2017)
                        .power(210)
                        .build())
                .build();

        User user9 = User.builder()
                .id(UUID.randomUUID())
                .name("Sara")
                .surname("White")
                .email("wht@gm.com")
                .age(22)
                .gender(Gender.FEMALE)
                .skills(new Skills[]{
                        Skills.builder()
                                .title("ruby")
                                .exp(2)
                                .build(),
                        Skills.builder()
                                .title("python")
                                .exp(1)
                                .build(),
                })
                .car(Car.builder()
                        .model("suzuki")
                        .year(2019)
                        .power(240)
                        .build())
                .build();

        User user10 = User.builder()
                .id(UUID.randomUUID())
                .name("Tom")
                .surname("Clarke")
                .email("clk@gm.com")
                .age(63)
                .gender(Gender.MALE)
                .skills(new Skills[]{
                        Skills.builder()
                                .title("fortran")
                                .exp(40)
                                .build(),
                })
                .car(Car.builder()
                        .model("bmw")
                        .year(2020)
                        .power(260)
                        .build())
                .build();

        // Створити HashSet з 10 об’єктів, проітерувати її, видалити всіх чоловіків
        HashSet<User> usersHashSet = new HashSet<>();
        usersHashSet.add(user1);
        usersHashSet.add(user2);
        usersHashSet.add(user3);
        usersHashSet.add(user4);
        usersHashSet.add(user5);
        usersHashSet.add(user6);
        usersHashSet.add(user7);
        usersHashSet.add(user8);
        usersHashSet.add(user9);
        usersHashSet.add(user10);
        System.out.println(usersHashSet);

        HashSet<User> onlyFemale = new HashSet<>(usersHashSet);
        onlyFemale.removeIf(u -> u.getGender() == Gender.MALE);
        System.out.println(onlyFemale);

        // Створити TreeSet з 10 об’єктів, посортовану за кількістю скілів від меньшого до більшого
        TreeSet<User> usersTreeSet = new TreeSet<>();
        usersTreeSet.add(user1);
        usersTreeSet.add(user2);
        usersTreeSet.add(user3);
        usersTreeSet.add(user4);
        usersTreeSet.add(user5);
        usersTreeSet.add(user6);
        usersTreeSet.add(user7);
        usersTreeSet.add(user8);
        usersTreeSet.add(user9);
        usersTreeSet.add(user10);
        System.out.println(usersTreeSet);
    }
}
