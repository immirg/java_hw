package homework2.task1;

import lombok.Builder;
import lombok.Data;

@Builder
public class Geo {
    private String lat;
    private String lng;
    @Override
    public String toString() {
        return "Geo{" + "lat='" + lat + ", lng='" + lng + '}';
    }
}
