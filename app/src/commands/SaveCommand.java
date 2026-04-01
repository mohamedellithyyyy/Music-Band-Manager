package commands;

import managers.CollectionManager;

/**
 * The type Save command.
 */
public class SaveCommand implements Command {
    private CollectionManager collectionManager;

    /**
     * Instantiates a new Save command.
     *
     * @param collectionManager the collection manager
     */
    public SaveCommand(CollectionManager collectionManager) {
        this.collectionManager = collectionManager;
    }

    @Override
    public void execute(String[] args) {
        collectionManager.save();
        System.out.println("Collection saved");
    }

    @Override
    public String getDescription() {
        return "Save collection to file";
    }
}