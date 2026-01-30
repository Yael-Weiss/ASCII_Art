package ascii_art.shell_command;

import java.util.List;
import java.util.function.Consumer;

/**
 * Command to update the character set based on the provided command name and arguments.
 */
public class UpdateCharsetCommand implements Command {
    private static final String ALL_CHARS_COMMAND = "all";
    private static final String SPACE_COMMAND = "space";
    private static final char SPACE_CHAR = ' ';
    private static final char SEPARATOR_CHAR = '-';
    private static final char MIN_CHAR = 32;
    private static final char MAX_CHAR = 126;
    private static final String INCORRECT_FORMAT_MASSAGE = "Did %s add due to incorrect format.";
    private char fromChar;
    private char toChar;
    private final String commandName;
    private final Consumer<Character> updateCharsetFunction;

    /**
     * Constructs an UpdateCharsetCommand with the specified command name and update function.
     *
     * @param commandName the name of the command
     * @param updateCharsetFunction the function to update the character set
     */
    public UpdateCharsetCommand(String commandName, Consumer<Character> updateCharsetFunction) {
        this.commandName = commandName;
        this.updateCharsetFunction = updateCharsetFunction;
    }

    /**
     * Parses the arguments to determine the range of characters to add to the character set.
     *
     * @param args the list of arguments
     * @throws IllegalArgumentException if the arguments are in an incorrect format
     */
    @Override
    public void parse(List<String> args) throws IllegalArgumentException {
        if (args.isEmpty()) {
            throw new IllegalArgumentException(String.format(INCORRECT_FORMAT_MASSAGE, commandName));
        }

        String whatToAdd = args.getFirst();

        if (whatToAdd.equals(ALL_CHARS_COMMAND)) {
            fromChar = MIN_CHAR;
            toChar = MAX_CHAR;
        } else if (whatToAdd.length() == 1 &&
                whatToAdd.charAt(0) >= MIN_CHAR && whatToAdd.charAt(0) <= MAX_CHAR) {
            fromChar = whatToAdd.charAt(0);
            toChar = whatToAdd.charAt(0);
        } else if (whatToAdd.equals(SPACE_COMMAND)) {
            fromChar = SPACE_CHAR;
            toChar = SPACE_CHAR;
        } else if (whatToAdd.length() == 3 && whatToAdd.charAt(1) == SEPARATOR_CHAR) {
            char a = whatToAdd.charAt(0);
            char b = whatToAdd.charAt(2);
            fromChar = (char) Math.min(a, b);
            toChar = (char) Math.max(a, b);
        } else {
            throw new IllegalArgumentException(String.format(INCORRECT_FORMAT_MASSAGE, commandName));
        }
    }

    /**
     * Executes the command to update the character set with the specified range of characters.
     */
    @Override
    public void execute() {
        for (char i = fromChar; i <= toChar; i++) {
            this.updateCharsetFunction.accept(i);
        }
    }
}
