package ascii_art;

import ascii_output.ConsoleAsciiOutput;
import image_char_matching.RoundMethod;
import utils.Resolution;
import ascii_art.shell_command.*;
import ascii_output.AsciiOutput;
import image.Image;
import image_char_matching.SubImgCharMatcher;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Map;
import java.util.TreeMap;

/**
 * The Shell class provides a command-line interface for generating ASCII art from images.
 */
public class Shell {
    private static final int IMAGE_PATH_ARG = 0;
    private static final String INPUT_REQUEST = ">>> ";
    private static final String EXIT_COMMAND = "exit";
    private static final String COMMAND_DELIMITER = " ";
    private static final String INCORRECT_COMMAND = "Did not execute due to incorrect command.";
    private static final int DEFAULT_RESOLUTION = 2;
    private static final char[] DEFAULT_CHARSET = "0123456789".toCharArray();
    private static final RoundMethod DEFAULT_ROUND_METHOD = RoundMethod.ABSOLUTE;

    private static final String VIEW_CHAR_SET_COMMAND = "chars";
    private static final String ADD_COMMAND = "add";
    private static final String REMOVE_COMMAND = "remove";
    private static final String RESOLUTION_COMMAND = "res";
    private static final String ROUND_COMMAND = "round";
    private static final String OUTPUT_COMMAND = "output";
    private static final String RUN_COMMAND = "asciiArt";

    private final Resolution resolution;
    private AsciiOutput asciiOutput;

    private final Map<String, Command> commands;
    private final SubImgCharMatcher charset;

    /**
     * Constructs a new Shell instance with default settings.
     */
    public Shell() {
        this.commands = new TreeMap<>();
        this.charset = new SubImgCharMatcher(DEFAULT_CHARSET);
        this.resolution = new Resolution(DEFAULT_RESOLUTION);
        this.asciiOutput = new ConsoleAsciiOutput();
        this.charset.setRoundMethod(DEFAULT_ROUND_METHOD);
    }

    /**
     * Runs the shell with the specified image path.
     *
     * @param imagePath the path to the image file
     * @throws IOException if an I/O error occurs
     */
    public void run(String imagePath) throws IOException {
        Image image = new Image(imagePath);

        initializeCommand(image);

        while (true) {
            System.out.print(INPUT_REQUEST);
            String input = KeyboardInput.readLine();

            if (input.equals(EXIT_COMMAND)) {
                break;
            }

            ArrayList<String> commandArgs = parseCommand(input);

            String commandName = commandArgs.isEmpty() ? "" : commandArgs.removeFirst();

            if (commands.containsKey(commandName)) {
                safeRunCommand(commands.get(commandName), commandArgs);
            } else {
                System.out.println(INCORRECT_COMMAND);
            }
        }
    }

    /**
     * Safely runs a command with the given arguments.
     *
     * @param command the command to run
     * @param commandArgs the arguments for the command
     */
    private void safeRunCommand(Command command, ArrayList<String> commandArgs) {
        try {
            command.parse(commandArgs);
            command.execute();
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }

    /**
     * Parses a command string into a list of arguments.
     *
     * @param command the command string
     * @return a list of command arguments
     */
    private ArrayList<String> parseCommand(String command) {
        String[] commandParts = command.split(COMMAND_DELIMITER);
        ArrayList<String> commandArgs = new ArrayList<>();
        Collections.addAll(commandArgs, commandParts);
        return commandArgs;
    }

    /**
     * Initializes the available commands for the shell.
     *
     * @param image the image to be processed
     */
    private void initializeCommand(Image image) {
        commands.put(VIEW_CHAR_SET_COMMAND, new ViewCharSetCommand(this.charset));
        commands.put(ADD_COMMAND, new UpdateCharsetCommand(ADD_COMMAND, this.charset::addChar));
        commands.put(REMOVE_COMMAND, new UpdateCharsetCommand(REMOVE_COMMAND, this.charset::removeChar));
        commands.put(RESOLUTION_COMMAND, new ResolutionCommand(this.resolution, image));
        commands.put(ROUND_COMMAND, new RoundCommand(this.charset));
        commands.put(OUTPUT_COMMAND, new OutputCommand(this::setOutputAscii));
        commands.put(RUN_COMMAND, new RunAsciiArtCommand(image, this.charset, this.resolution,
                this::printByAsciiOutput));
    }

    /**
     * Sets the ASCII output method.
     *
     * @param asciiOutput the ASCII output method
     */
    private void setOutputAscii(AsciiOutput asciiOutput) {
        this.asciiOutput = asciiOutput;
    }

    /**
     * Prints the ASCII output using the current output method.
     *
     * @param output the ASCII output to print
     */
    private void printByAsciiOutput(char[][] output) {
        asciiOutput.out(output);
    }

    /**
     * The main method to start the shell.
     *
     * @param args the command-line arguments
     */
    public static void main(String[] args) {
        if (args.length != 1) {
            System.exit(0);
        }

        String imagePath = args[IMAGE_PATH_ARG];

        try {
            new Shell().run(imagePath);
        } catch (IOException e) {
            System.exit(0);
        }
    }
}
