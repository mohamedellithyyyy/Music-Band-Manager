package commands;

/**
 * The interface Command.
 */
public interface Command {
    /**
     * Execute.
     *
     * @param args the args
     */
    void execute(String[] args);

    /**
     * Gets description.
     *
     * @return the description
     */
    String getDescription();
}
