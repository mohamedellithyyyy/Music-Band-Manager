import managers.CollectionManager;
import managers.FileManager;
import commands.CommandManager;

/**
 * The type Main.
 */
public class Main {
    /**
     * The entry point of application.
     *
     * @param args the input arguments
     */
    public static void main(String[] args) {
        FileManager fileManager = new FileManager();
        CollectionManager collectionManager = new CollectionManager(fileManager);
        collectionManager.load();

        CommandManager commandManager = new CommandManager(collectionManager, fileManager);
        commandManager.run();
    }
}
