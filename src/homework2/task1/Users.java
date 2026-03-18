package homework2.task1;

import lombok.Builder;
import lombok.Data;

@Builder
public class Users {
    private int id;
    private String name;
    private String username;
    private String email;
    private Address address;
    private String phone;
    private String website;
    private Company company;
    @Override
    public String toString() {
        return "Users{" + "id=" + id + ", name='" + name + ", username='" + username + ", email='" + email + ", address=" + address + ", phone='" + phone + ", website='" + website + ", company=" + company + '}';
    }
}
