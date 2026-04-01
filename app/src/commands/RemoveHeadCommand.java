package commands;

import managers.CollectionManager;
import models.MusicBand;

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
        MusicBand band = collectionManager.removeHead();
        if (band == null) {
            System.out.println("Collection is empty");
            return;
        }
        System.out.println("Removed: " + band);
    }

    @Override
    public String getDescription() {
        return "Show and remove first element";
    }
}