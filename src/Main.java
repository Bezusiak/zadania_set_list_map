import java.util.Scanner;
import collections.*;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n=== MENU KOLEKCJI ===");
            System.out.println("1. Set (HashSet / TreeSet)");
            System.out.println("2. List (ArrayList / LinkedList)");
            System.out.println("3. Map (HashMap / TreeMap)");
            System.out.println("0. Wyjście");
            System.out.print("Wybierz opcję: ");

            choice = scanner.nextInt();
            scanner.nextLine(); // usunięcie znaku nowej linii

            switch (choice) {
                case 1 -> SetDemo.run();
                case 2 -> ListDemo.run();
                case 3 -> MapDemo.run();
                case 0 -> System.out.println("Koniec programu.");
                default -> System.out.println("Niepoprawna opcja!");
            }
        } while (choice != 0);
    }
}
