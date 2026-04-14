package commands;

import managers.CollectionManager;
import models.MusicBand;
import utility.ConsoleUtils;

/**
 * The type Remove head command.
 */
public class RemoveHeadCommand implements Command {
    private CollectionManager collectionManager;

    /**
     * Instantiates a new Remove head command.
     *
     * @param collectionManager the collection manager
     */
    public RemoveHeadCommand(CollectionManager collectionManager) {
        this.collectionManager = collectionManager;
    }

    @Override
    public void execute(String[] args) {
        if (collectionManager.size() == 0) {
            System.out.println("Collection is empty. Nothing to remove.");
            return;
        }
        MusicBand band = collectionManager.removeHead();
        System.out.println("Removed head element:");
        ConsoleUtils.printBandFull(band);
    }

    @Override
    public String getDescription() {
        return "Remove and display the first element of the collection";
    }
}