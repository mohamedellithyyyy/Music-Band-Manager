package commands;

import managers.CollectionManager;

/**
 * The type Clear command.
 */
public class ClearCommand implements Command {
    private CollectionManager collectionManager;

    /**
     * Instantiates a new Clear command.
     *
     * @param collectionManager the collection manager
     */
    public ClearCommand(CollectionManager collectionManager) {
        this.collectionManager = collectionManager;
    }

    @Override
    public void execute(String[] args) {
        collectionManager.clear();
        System.out.println("Collection cleared");
    }

    @Override
    public String getDescription() {
        return "Clear the collection";
    }
}