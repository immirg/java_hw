package homework2.task1;

import lombok.Builder;
import lombok.Data;

@Builder
public class Company {
    private String name;
    private String catchPhrase;
    private String bs;
    @Override
    public String toString() {
        return "Company{" + "name='" + name + ", catchPhrase='" + catchPhrase + ", bs='" + bs + '}';
    }
}
