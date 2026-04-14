package commands;

import managers.CollectionManager;
import managers.InputManager;
import models.MusicBand;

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
        if (collectionManager.size() == 0) {
            System.out.println("Collection is empty. Nothing to remove.");
            return;
        }

        MusicBand inputBand = inputManager.readMusicBand();
        int beforeSize = collectionManager.size();
        collectionManager.removeLower(inputBand);
        int removed = beforeSize - collectionManager.size();

        if (removed == 0) {
            System.out.println("No bands were lower than the given element.");
        } else {
            System.out.println("Removed " + removed + " band(s) successfully.");
        }
    }

    @Override
    public String getDescription() {
        return "Remove all bands lower than the given element";
    }
}