package batallanaval.view;

import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;

/** Menu de consola: solo muestra opciones y lee la eleccion del usuario. */
public class ConsoleMenu {

    private final Scanner scanner;

    public ConsoleMenu(Scanner scanner) {
        this.scanner = scanner;
    }

    /** Devuelve el numero de version elegido (1..options.size()). */
    public int chooseVersion(List<String> options) {
        while (true) {
            System.out.println("Elige la version:");
            printOptions(options);
            int choice = readInt();
            if (choice >= 1 && choice <= options.size()) {
                return choice;
            }
            System.out.println("Opcion invalida.");
        }
    }

    public boolean confirm(String prompt) {
        System.out.print(prompt);
        return scanner.hasNext() && scanner.next().equalsIgnoreCase("s");
    }

    private void printOptions(List<String> labels) {
        for (int i = 0; i < labels.size(); i++) {
            System.out.println((i + 1) + ". " + labels.get(i));
        }
        System.out.print("Opcion: ");
    }

    private int readInt() {
        while (true) {
            try {
                return scanner.nextInt();
            } catch (InputMismatchException e) {
                System.out.println("Entrada invalida. Usa un numero.");
                scanner.nextLine();
            }
        }
    }
}
