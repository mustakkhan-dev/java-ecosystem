import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class CollectionsDemo {
    public static void main(String[] args) {
        List<String> list = new ArrayList<>(List.of("Scala", "Java", "Kotlin", "Groovy"));
        Collections.sort(list);
        System.out.println("Sorted List: " + list);

        Set<Integer> unique = new HashSet<>(List.of(10, 20, 20, 30, 10, 40));
        System.out.println("Unique Set: " + unique);

        Map<String, Integer> releaseYear = new HashMap<>();
        releaseYear.put("Java", 1995);
        releaseYear.put("Scala", 2004);
        releaseYear.put("Clojure", 2007);
        releaseYear.put("Kotlin", 2011);
        System.out.println("Map entries:");
        releaseYear.forEach((lang, year) -> System.out.println("  " + lang + " -> " + year));
    }
}
