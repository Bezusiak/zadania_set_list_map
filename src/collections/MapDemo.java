package collections;

import java.util.*;
import model.Person;

public class MapDemo {
    public static void run() {
        System.out.println("\n=== HashMap vs TreeMap ===");

        Map<String, Person> hashMap = new HashMap<>();
        hashMap.put("a", new Person("Bartek", 22));
        hashMap.put("b", new Person("Kasia", 20));
        hashMap.put("c", new Person("Ania", 19));

        System.out.println("HashMap (kolejność przypadkowa):");
        for (String key : hashMap.keySet()) {
            System.out.println(key + " => " + hashMap.get(key));
        }

        Map<String, Person> treeMap = new TreeMap<>(hashMap);
        System.out.println("\nTreeMap (posortowane po kluczu):");
        treeMap.forEach((k, v) -> System.out.println(k + " => " + v));
    }
}
