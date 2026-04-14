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

    /**
     * Executes the command and prints the sum of participants.
     *
     * @param args command arguments (not used)
     */
    @Override
    public void execute(String[] args) {
        if (collectionManager.size() == 0) {
            System.out.println("Collection is empty. Sum = 0");
            return;
        }
        System.out.println("Sum of participants: " + collectionManager.sumOfParticipants());
    }

    /**
     * Returns the command description.
     *
     * @return description of the command
     */
    @Override
    public String getDescription() {
        return "Show sum of numberOfParticipants";
    }
}