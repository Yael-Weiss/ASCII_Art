package ascii_art.shell_command;

import utils.Resolution;
import image.Image;

import java.util.List;

/**
 * Command to adjust the resolution of an image.
 */
public class ResolutionCommand implements Command {
    private static final String INCORRECT_FORMAT_MASSAGE = "Did not execute due to incorrect format.";
    private static final String RESOLUTION_SET_MESSAGE = "Resolution set to %d.\n";
    private static final String INCREASE_COMMAND = "up";
    private static final String DECREASE_COMMAND = "down";
    private static final float RESOLUTION_MULTIPLIER = 2f;
    private static final String EXCEEDING_BOUNDARIES_MESSAGE = "Did not change resolution due to exceeding " +
            "boundaries.";
    private final Resolution resolution;
    private float resolutionMultiplier;

    /**
     * Constructs a ResolutionCommand with the specified resolution and image.
     *
     * @param resolution the resolution to be adjusted
     * @param image the image whose resolution is to be set
     */
    public ResolutionCommand(Resolution resolution, Image image) {
        this.resolution = resolution;
        this.resolution.setMaxCharsPerRow(image.getWidth());
        this.resolution.setMinCharsPerRow(Math.max(1, image.getWidth() / image.getHeight()));
    }

    /**
     * Parses the command arguments to determine the resolution adjustment direction.
     *
     * @param args the list of arguments for the command
     * @throws IllegalArgumentException if the format of the arguments is incorrect
     */
    @Override
    public void parse(List<String> args) throws IllegalArgumentException {
        if (args.isEmpty()) {
            resolutionMultiplier = 1;
            return;
        }

        String direction = args.getFirst();

        switch (direction) {
            case INCREASE_COMMAND -> resolutionMultiplier = RESOLUTION_MULTIPLIER;
            case DECREASE_COMMAND -> resolutionMultiplier = 1 / RESOLUTION_MULTIPLIER;
            default -> throw new IllegalArgumentException(INCORRECT_FORMAT_MASSAGE);
        }
    }
    
    /**
     * Executes the resolution adjustment command.
     */
    @Override
    public void execute() {
        int newResolution = (int) (resolution.getCharsPerRow() * resolutionMultiplier);
        boolean didChanged = resolution.setCharsPerRow(newResolution);

        if (!didChanged) {
            System.out.println(EXCEEDING_BOUNDARIES_MESSAGE);
            return;
        }

        System.out.printf(RESOLUTION_SET_MESSAGE, resolution.getCharsPerRow());
    }
}
