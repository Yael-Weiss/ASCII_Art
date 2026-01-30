package ascii_art.shell_command;

import java.util.List;

/**
 * Interface representing a command that can be parsed and executed.
 */
public interface Command {

    /**
     * Parses the given arguments.
     *
     * @param args the list of arguments to parse
     */
    default void parse(List<String> args) {}

    /**
     * Executes the command.
     */
    void execute();
}