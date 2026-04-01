package commands;

import managers.CollectionManager;
import managers.InputManager;

/**
 * The type Remove lower command.
 */
public class RemoveLowerCommand implements Command {
    private CollectionManager collectionManager;
    private InputManager inputManager;

    /**
     * Instantiates a new Remove lower command.
     *
     * @param collectionManager the collection manager
     * @param inputManager      the input manager
     */
    public RemoveLowerCommand(CollectionManager collectionManager, InputManager inputManager) {
        this.collectionManager = collectionManager;
        this.inputManager = inputManager;
    }

    @Override
    public void execute(String[] args) {
        collectionManager.removeLower(inputManager.readMusicBand());
        System.out.println("Bands removed successfully");
    }

    @Override
    public String getDescription() {
        return "Remove all bands lower than given";
    }
}