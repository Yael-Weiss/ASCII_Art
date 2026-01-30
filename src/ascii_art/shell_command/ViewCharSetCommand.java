package ascii_art.shell_command;

import image_char_matching.SubImgCharMatcher;

import java.util.*;

/**
 * Command to view the character set used in image character matching.
 */
public class ViewCharSetCommand implements Command {
    private final SubImgCharMatcher charSet;

    /**
     * Constructs a new ViewCharSetCommand with the specified character set matcher.
     *
     * @param charSet the character set matcher
     */
    public ViewCharSetCommand(SubImgCharMatcher charSet) {
        this.charSet = charSet;
    }

    /**
     * Executes the command to display the available character set.
     */
    public void execute() {
        List<Character> availableChars = charSet.getAllChars();
        Collections.sort(availableChars);

        for (Character c : availableChars) {
            System.out.print(c);
        }
        System.out.println();
    }
}