package commands;

import managers.CollectionManager;

/**
 * The type Remove by id command.
 */
public class RemoveByIdCommand implements Command {
    private CollectionManager collectionManager;

    /**
     * Instantiates a new Remove by id command.
     *
     * @param collectionManager the collection manager
     */
    public RemoveByIdCommand(CollectionManager collectionManager) {
        this.collectionManager = collectionManager;
    }

    @Override
    public void execute(String[] args) {
        if (args.length == 0) {
            System.out.println("Usage: remove_by_id <id>");
            return;
        }
        try {
            int id = Integer.parseInt(args[0]);
            if (collectionManager.removeById(id)) {
                System.out.println("Band removed successfully");
            } else {
                System.out.println("Band with id " + id + " not found");
            }
        } catch (NumberFormatException e) {
            System.out.println("Error: id must be a number");
        }
    }

    @Override
    public String getDescription() {
        return "Remove band by id. Usage: remove_by_id <id>";
    }
}