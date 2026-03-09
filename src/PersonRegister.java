import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Scanner;

public class PersonRegister {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        List<Person> register = new ArrayList<>();

        // Startpersoner
        register.add(new Person("Anna", 1990));
        register.add(new Person("Berit", 1955));
        register.add(new Person("Carl", 2005));
        register.add(new Person("David", 1982));

        boolean kör = true;

        while (kör) {

            System.out.println("\n--- Personregister ---");
            System.out.println("1. Lägg till person");
            System.out.println("2. Sök person");
            System.out.println("3. Ta bort person");
            System.out.println("4. Visa alla");
            System.out.println("0. Avsluta");

            int val = scanner.nextInt();
            scanner.nextLine();

            if (val == 1) {

                System.out.print("Namn: ");
                String namn = scanner.nextLine();

                System.out.print("Födelseår: ");
                int år = scanner.nextInt();

                register.add(new Person(namn, år));

                System.out.println("Person tillagd.");

            }

            else if (val == 2) {

                System.out.print("Skriv namn att söka: ");
                String sök = scanner.nextLine();

                for (Person p : register) {
                    if (p.getNamn().equals(sök)) {
                        System.out.println("Hittad: " + p);
                    }
                }

            }

            else if (val == 3) {

                System.out.print("Vilket namn ska tas bort? ");
                String namn = scanner.nextLine();

                Iterator<Person> it = register.iterator();

                while (it.hasNext()) {
                    Person p = it.next();

                    if (p.getNamn().equals(namn)) {
                        it.remove();
                        System.out.println("Person borttagen.");
                    }
                }

            }

            else if (val == 4) {

                for (Person p : register) {
                    System.out.println(p);
                }

            }

            else if (val == 0) {
                kör = false;
            }
        }
    }
}