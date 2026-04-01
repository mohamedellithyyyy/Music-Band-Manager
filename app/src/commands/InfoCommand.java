package commands;

import managers.CollectionManager;

/**
 * The type Info command.
 */
public class InfoCommand implements Command {
    private CollectionManager collectionManager;

    /**
     * Instantiates a new Info command.
     *
     * @param collectionManager the collection manager
     */
    public InfoCommand(CollectionManager collectionManager) {
        this.collectionManager = collectionManager;
    }

    @Override
    public void execute(String[] args) {
        System.out.println(collectionManager.getInfo());
    }

    @Override
    public String getDescription() {
        return "Show collection info";
    }
}