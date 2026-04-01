package commands;

import managers.CollectionManager;

/**
 * The type Sum of participants command.
 */
public class SumOfParticipantsCommand implements Command {
    private CollectionManager collectionManager;

    /**
     * Instantiates a new Sum of participants command.
     *
     * @param collectionManager the collection manager
     */
    public SumOfParticipantsCommand(CollectionManager collectionManager) {
        this.collectionManager = collectionManager;
    }

    @Override
    public void execute(String[] args) {
        System.out.println("Sum of participants: " + collectionManager.sumOfParticipants());
    }

    @Override
    public String getDescription() {
        return "Show sum of numberOfParticipants";
    }
}