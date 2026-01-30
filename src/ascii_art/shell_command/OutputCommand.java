package ascii_art.shell_command;

import ascii_output.AsciiOutput;
import ascii_output.ConsoleAsciiOutput;
import ascii_output.HtmlAsciiOutput;

import java.util.List;
import java.util.function.Consumer;

/**
 * The OutputCommand class implements the Command interface and is responsible for
 * changing the output method for ASCII art generation.
 */
public class OutputCommand implements Command {
    private static final String INCORRECT_FORMAT_MASSAGE = "Did not change output method due to incorrect " +
            "format.";
    private static final String CONSOLE_COMMAND = "console";
    private static final String HTML_COMMAND = "html";
    private static final String HTML_OUTPUT_FILE = "out.html";
    private static final String HTML_OUTPUT_FONT = "Courier New";

    private AsciiOutput outputAscii;
    private final Consumer<AsciiOutput> setOutputAscii;

    /**
     * Constructs an OutputCommand with the specified Consumer to set the output method.
     *
     * @param setOutputAscii a Consumer that accepts an AsciiOutput to set the output method
     */
    public OutputCommand(Consumer<AsciiOutput> setOutputAscii) {
        this.setOutputAscii = setOutputAscii;
    }


    /**
     * Parses the given arguments to determine the output method.
     *
     * @param args a list of arguments where the first argument specifies the output method
     * @throws IllegalArgumentException if the number of arguments is not 1 or the argument is invalid
     */
    @Override
    public void parse(List<String> args) throws IllegalArgumentException {
        if (args.size() != 1) {
            throw new IllegalArgumentException(INCORRECT_FORMAT_MASSAGE);
        }

        String direction = args.getFirst();

        switch (direction) {
            case CONSOLE_COMMAND -> outputAscii = new ConsoleAsciiOutput();
            case HTML_COMMAND -> outputAscii = new HtmlAsciiOutput(HTML_OUTPUT_FILE, HTML_OUTPUT_FONT);
            default -> throw new IllegalArgumentException(INCORRECT_FORMAT_MASSAGE);
        }
    }

    /**
     * Executes the command to set the output method.
     */
    @Override
    public void execute() {
        setOutputAscii.accept(outputAscii);
    }
}
