package homework4.task2;

import java.util.ArrayList;
import java.util.Comparator;

public class Main {
    public static void main(String[] args) {
        ArrayList<String> list = new ArrayList<>();
        list.add("printing");
        list.add("centuries");
        list.add("desktop");
        list.add("more-or-less");
        list.add("readable");
        list.add("including");
        list.add("type");
        list.add("galley");
        list.add("zoom");
        list.add("infancy");
        list.add("sometimes");
        list.add("humour");
        list.add("passage");
        list.add("long");
        list.add("survived");
        list.add("recently");
        list.add("apple");
        System.out.println(list);
        list.sort(Comparator.comparing(o -> o));
        System.out.println(list);

    }
}
