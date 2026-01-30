package ascii_art.shell_command;

import utils.Resolution;
import ascii_art.AsciiArtAlgorithm;
import image.Image;
import image_char_matching.SubImgCharMatcher;
import java.util.function.Consumer;


/**
 * This class represents a command to run the ASCII art algorithm.
 */
public class RunAsciiArtCommand implements Command {
    private static final String CHARSET_TOO_SMALL = "Did not execute. Charset is too small.";
    private static final int MINIMUM_CHARSET_SIZE = 2;

    private final Image image;
    private final SubImgCharMatcher subImgCharMatcher;
    private final Resolution resolution;
    private final Consumer<char[][]> printAsciiArt;

    /**
     * Constructs a new RunAsciiArtCommand.
     *
     * @param image the image to be converted to ASCII art
     * @param subImgCharMatcher the matcher to find characters for sub-images
     * @param resolution the resolution for the ASCII art
     * @param printAsciiArt the consumer to handle the output ASCII art
     */
    public RunAsciiArtCommand(Image image, SubImgCharMatcher subImgCharMatcher, Resolution resolution,
                              Consumer<char[][]> printAsciiArt) {
        this.image = image;
        this.subImgCharMatcher = subImgCharMatcher;
        this.resolution = resolution;
        this.printAsciiArt = printAsciiArt;
    }

    /**
     * Executes the command to generate and print ASCII art.
     *
     * @throws IllegalArgumentException if the charset size is too small
     */
    @Override
    public void execute() {
        if (subImgCharMatcher.getAllChars().size() < MINIMUM_CHARSET_SIZE) {
            throw new IllegalArgumentException(CHARSET_TOO_SMALL);
        }

        AsciiArtAlgorithm algorithm = new AsciiArtAlgorithm(image, subImgCharMatcher, resolution);
        char[][] output = algorithm.run();
        printAsciiArt.accept(output);
    }
}
