package ascii_art.shell_command;

import image_char_matching.RoundMethod;
import image_char_matching.SubImgCharMatcher;

import java.util.List;

/**
 * The RoundCommand class implements the Command interface and is responsible for
 * changing the rounding method of a SubImgCharMatcher instance based on the provided arguments.
 */
public class RoundCommand implements Command {
    private static final String INCORRECT_FORMAT_MASSAGE = "Did not change rounding method due to incorrect" +
            " format.";
    private static final String ABS_COMMAND = "abs";
    private static final String UP_COMMAND = "up";
    private static final String DOWN_COMMAND = "down";
    private final SubImgCharMatcher subImgCharMatcher;
    private RoundMethod roundMethod;

    /**
     * Constructs a RoundCommand with the specified SubImgCharMatcher.
     *
     * @param subImgCharMatcher the SubImgCharMatcher instance to be modified
     */
    public RoundCommand(SubImgCharMatcher subImgCharMatcher) {
        this.subImgCharMatcher = subImgCharMatcher;
    }

    /**
     * Parses the provided arguments to determine the rounding method.
     *
     * @param args the list of arguments
     * @throws IllegalArgumentException if the arguments are empty or invalid
     */
    @Override
    public void parse(List<String> args) throws IllegalArgumentException {
        if (args.isEmpty()) {
            throw new IllegalArgumentException(INCORRECT_FORMAT_MASSAGE);
        }

        String direction = args.getFirst();

        switch (direction) {
            case ABS_COMMAND -> roundMethod = RoundMethod.ABSOLUTE;
            case UP_COMMAND -> roundMethod = RoundMethod.CEILING;
            case DOWN_COMMAND -> roundMethod = RoundMethod.FLOOR;
            default -> throw new IllegalArgumentException(INCORRECT_FORMAT_MASSAGE);
        }
    }

    /**
     * Executes the command to set the rounding method of the SubImgCharMatcher.
     */
    @Override
    public void execute() {
        subImgCharMatcher.setRoundMethod(roundMethod);
    }
}
