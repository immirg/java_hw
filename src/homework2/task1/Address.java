package homework2.task1;

import lombok.Builder;
import lombok.Data;

import java.util.Map;
@Builder
public class Address {
    private String street;
    private String suite;
    private String city;
    private String zipcode;
    private Geo geo;
    @Override
    public String toString() {
        return "Address{" + "street='" + street + ", suite='" + suite + ", city='" + city + ", zipcode='" + zipcode + ", geo=" + geo + '}';
    }
}
