package commands;

import managers.CollectionManager;
import managers.InputManager;
import models.MusicBand;

/**
 * The type Add command.
 */
public class AddCommand implements Command {
    private CollectionManager collectionManager;
    private InputManager inputManager;

    /**
     * Instantiates a new Add command.
     *
     * @param collectionManager the collection manager
     * @param inputManager      the input manager
     */
    public AddCommand(CollectionManager collectionManager, InputManager inputManager) {
        this.collectionManager = collectionManager;
        this.inputManager = inputManager;
    }

    @Override
    public void execute(String[] args) {
        MusicBand band = inputManager.readMusicBand();
        collectionManager.add(band);
        System.out.println("Band added successfully with ID: " + band.getId());
    }

    @Override
    public String getDescription() {
        return "Add a new band";
    }
}