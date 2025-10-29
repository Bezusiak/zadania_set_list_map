package collections;

import java.util.*;
import model.Person;
import model.PersonByNameComparator;

public class SetDemo {
    public static void run() {
        System.out.println("\n=== HashSet vs TreeSet ===");

        // HashSet – kolejność nieokreślona
        Set<Person> hashSet = new HashSet<>();
        hashSet.add(new Person("Kasia", 20));
        hashSet.add(new Person("Bartek", 22));
        hashSet.add(new Person("Bartek", 22)); // duplikat
        hashSet.add(new Person("Ania", 19));

        System.out.println("HashSet: ");
        for (Person p : hashSet) {
            System.out.println(p);
        }

        // TreeSet – posortowane według Comparable (wiek)
        Set<Person> treeSet = new TreeSet<>();
        treeSet.addAll(hashSet);

        System.out.println("\nTreeSet (sortowanie po wieku): ");
        for (Person p : treeSet) {
            System.out.println(p);
        }

        // TreeSet z Comparator
        Set<Person> treeSetByName = new TreeSet<>(new PersonByNameComparator());
        treeSetByName.addAll(hashSet);

        System.out.println("\nTreeSet (sortowanie po imieniu): ");
        for (Person p : treeSetByName) {
            System.out.println(p);
        }
    }
}
