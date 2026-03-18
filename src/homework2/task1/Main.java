package homework2.task1;

public class Main {
    public static void main(String[] args) {
        Users user = Users.builder()
                .id(1)
                .name("Leanne Graham")
                .username("Bret")
                .email("Sincere@april.biz")
                .address(
                        Address.builder()
                                .street("Kulas Light")
                                .suite("Apt. 556")
                                .city("Gwenborough")
                                .zipcode("92998-3874")
                                .geo(
                                        Geo.builder()
                                                .lat("-37.3159")
                                                .lng("81.1496")
                                                .build()
                                )
                                .build()
                )
                .phone("1-770-736-8031 x56442")
                .website("hildegard.org")
                .company(
                        Company.builder()
                                .name("Romaguera-Crona")
                                .catchPhrase("Multi-layered client-server neural-net")
                                .bs("harness real-time e-markets")
                                .build()
                )
                .build();
        System.out.println(user);
    }
}
