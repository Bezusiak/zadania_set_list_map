package collections;

import java.util.*;
import model.Person;

public class ListDemo {
    public static void run() {
        System.out.println("\n=== ArrayList vs LinkedList ===");

        List<Person> arrayList = new ArrayList<>();
        List<Person> linkedList = new LinkedList<>();

        arrayList.add(new Person("Kasia", 20));
        arrayList.add(new Person("Bartek", 22));
        linkedList.addAll(arrayList);

        System.out.println("ArrayList:");
        for (Person p : arrayList) System.out.println(p);

        System.out.println("\nLinkedList:");
        linkedList.forEach(System.out::println);

        arrayList.remove(0);
        linkedList.remove(0);

        System.out.println("\nPo usunięciu pierwszego elementu:");
        System.out.println("ArrayList: " + arrayList);
        System.out.println("LinkedList: " + linkedList);
    }
}
