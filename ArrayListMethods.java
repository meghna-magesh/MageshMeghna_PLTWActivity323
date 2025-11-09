import java.util.ArrayList;
import java.util.Scanner;

public class ArrayListMethods {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        ArrayList<String> animals = new ArrayList<String>();
        animals.add("Dog");
        animals.add("Cat");
        animals.add("Rabbit");

        boolean running = true;
        while (running) {

            System.out.println(animals);
            System.out.print("Would you like to (a)dd, (i)nsert, (r)emove, Re(p)lace or (q)uit? ");
            String command = input.nextLine().trim().toLowerCase();

            if (command.equals("a")) {
                System.out.print("Enter an animal: ");
                String newAnimal = input.nextLine();
                animals.add(newAnimal);

            } else if (command.equals("i")) {
                System.out.print("Enter an animal: ");
                String newAnimal = input.nextLine();
                System.out.print("Enter a position: ");
                int position = Integer.parseInt(input.nextLine());

                if (position < 1 || position > animals.size() + 1) {
                    System.out.println("Bad position!");
                } else {
                    animals.add(position - 1, newAnimal);
                }

            } else if (command.equals("r")) {
                System.out.print("Enter a position: ");
                int position = Integer.parseInt(input.nextLine());

                if (position < 1 || position > animals.size()) {
                    System.out.println("Bad position!");
                } else {
                    animals.remove(position - 1);
                }

            } else if (command.equals("p")) {
                System.out.print("Enter an animal: ");
                String newAnimal = input.nextLine();
                System.out.print("Enter a position: ");
                int position = Integer.parseInt(input.nextLine());

                if (position < 1 || position > animals.size()) {
                    System.out.println("Bad position!");
                } else {
                    animals.set(position - 1, newAnimal);
                }

            } else if (command.equals("q")) {
                running = false;
                System.out.println("End Session.");

            } else {
                System.out.println("Invalid command!");
            }
        }

        input.close();
    }
}
