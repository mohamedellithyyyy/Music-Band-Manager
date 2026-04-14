package commands;

import java.util.Map;

/**
 * The type Help command.
 */
public class HelpCommand implements Command {
    private Map<String, Command> commands;

    /**
     * Instantiates a new Help command.
     *
     * @param commands the commands
     */
    public HelpCommand(Map<String, Command> commands) {
        this.commands = commands;
    }

    @Override

    public void execute(String[] args) {
        if (args.length > 0) {
            Command cmd = commands.get(args[0].toLowerCase());
            if (cmd == null) {
                System.out.println("Unknown command: " + args[0]);
            } else {
                System.out.println(args[0] + " - " + cmd.getDescription());
            }
            return;
        }
        commands.entrySet().stream()
                .sorted(Map.Entry.comparingByKey())
                .forEach(e -> System.out.println(e.getKey() + " - " + e.getValue().getDescription()));
    }

    @Override
    public String getDescription() {
        return "Show available commands. Usage: help [command_name]";
    }
}