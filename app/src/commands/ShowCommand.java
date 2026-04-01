package commands;

import managers.CollectionManager;
import utility.ConsoleUtils;

import java.util.Scanner;

/**
 * The type Show command.
 */
public class ShowCommand implements Command {
    private CollectionManager collectionManager;
    private Scanner scanner;

    /**
     * Instantiates a new Show command.
     *
     * @param collectionManager the collection manager
     * @param scanner           the scanner
     */
    public ShowCommand(CollectionManager collectionManager, Scanner scanner) {
        this.collectionManager = collectionManager;
        this.scanner = scanner;
    }

    @Override
    public void execute(String[] args) {
        if (collectionManager.size() == 0) {
            System.out.println("Collection is empty");
            return;
        }

        System.out.println("Display as: [1] Table  [2] List");
        System.out.print("> ");
        String choice = scanner.nextLine().trim();

        if (choice.equals("1")) {
            ConsoleUtils.printBandsTable(collectionManager.getAll());
        } else if (choice.equals("2")) {
            collectionManager.getAll().forEach(ConsoleUtils::printBandFull);
        } else {
            System.out.println("Invalid choice, showing as table");
            ConsoleUtils.printBandsTable(collectionManager.getAll());
        }
    }

    @Override
    public String getDescription() {
        return "Show all bands";
    }
}