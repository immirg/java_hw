package homework4.task5;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Main {
    public static void main(String[] args) {
        //створити ArrayList зі словами на 15-20 елементів.
        //– відсортувати його за алфавітом.
        //*– відфільтрувати слова довжиною менше ніж 4 символи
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

        Collections.sort(list);
        System.out.println(list);

        Stream<String> stream = list.stream();
        List<String> sorted = stream.filter(word -> word.length() > 4).toList();
        System.out.println(sorted);
    }
}
