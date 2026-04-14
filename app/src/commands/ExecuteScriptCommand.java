package commands;

import managers.CollectionManager;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.util.HashSet;
import java.util.Set;

/**
 * The type Execute script command.
 */
public class ExecuteScriptCommand implements Command {

    private final CollectionManager collectionManager;
    private final CommandManager commandManager;

    /**
     * Tracks currently running scripts to prevent recursion.
     */
    private static final Set<String> runningScripts = new HashSet<>();

    /**
     * Instantiates a new Execute script command.
     *
     * @param collectionManager the collection manager
     * @param commandManager    the command manager
     */
    public ExecuteScriptCommand(CollectionManager collectionManager, CommandManager commandManager) {
        this.collectionManager = collectionManager;
        this.commandManager = commandManager;
    }

    @Override
    public void execute(String[] args) {
        if (args.length == 0) {
            System.out.println("Usage: execute_script <file_name>");
            return;
        }

        String filePath;

        try {
            File file = new File(args[0]).getCanonicalFile();
            filePath = file.getAbsolutePath();

            if (runningScripts.contains(filePath)) {
                System.out.println("Error: recursive script call detected: " + filePath);
                return;
            }

            runningScripts.add(filePath);

            try (BufferedReader br = new BufferedReader(new FileReader(file))) {
                String line;
                while ((line = br.readLine()) != null) {
                    line = line.trim();
                    if (line.isEmpty()) continue;

                    System.out.println("> " + line);

                    String[] parts = line.split("\\s+", 2);
                    String commandName = parts[0].toLowerCase();
                    String[] cmdArgs = parts.length > 1
                            ? parts[1].trim().split("\\s+")
                            : new String[0];

                    commandManager.executeCommand(commandName, cmdArgs);
                }
            } finally {
                runningScripts.remove(filePath);
            }

        } catch (Exception e) {
            System.out.println("Error executing script: " + e.getMessage());
        }
    }

    @Override
    public String getDescription() {
        return "Execute commands from a script file. Usage: execute_script <file_name>";
    }
}