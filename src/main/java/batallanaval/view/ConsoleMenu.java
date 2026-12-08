package batallanaval.view;

import batallanaval.factory.GameFactory;
import batallanaval.factory.GameOption;
import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;

/** Menu de consola generico: elige una version y su parametro extra si hace falta. */
public class ConsoleMenu {

    private final Scanner scanner;

    public ConsoleMenu(Scanner scanner) {
        this.scanner = scanner;
    }

    public GameFactory choose(List<GameOption> options) {
        GameOption option = chooseOption(options);
        String choice = option.needsChoice() ? chooseChoice(option) : null;
        return option.create(choice);
    }

    private GameOption chooseOption(List<GameOption> options) {
        while (true) {
            System.out.println("Elige la version:");
            printOptions(options.stream().map(GameOption::label).toList());
            int index = readInt() - 1;
            if (index >= 0 && index < options.size()) {
                return options.get(index);
            }
            System.out.println("Opcion invalida.");
        }
    }

    private String chooseChoice(GameOption option) {
        while (true) {
            System.out.println("Elige el tipo objetivo:");
            printOptions(option.choices());
            int index = readInt() - 1;
            if (index >= 0 && index < option.choices().size()) {
                return option.choices().get(index);
            }
            System.out.println("Opcion invalida.");
        }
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
