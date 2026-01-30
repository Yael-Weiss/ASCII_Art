package ascii_art;

import image.Image;
import image.ImageModifier;
import image_char_matching.SubImgCharMatcher;
import utils.Resolution;
/**
 * This class is responsible for generating the ASCII art from the image.
 * It uses the SubImgCharMatcher to get the character that best represents the
 * brightness of the sub-image.
 */
public class AsciiArtAlgorithm {

    private Image image;
    private final SubImgCharMatcher subImgCharMatcher;
    private final Resolution resolution;
    private final AlgorithmCache algorithmCache;

    /**
     * Constructs an AsciiArtAlgorithm with the specified image, sub-image character matcher, and resolution.
     *
     * @param image the image to be converted to ASCII art
     * @param subImgCharMatcher the matcher to find characters based on image brightness
     * @param resolution the resolution for the ASCII art
     */
    public AsciiArtAlgorithm(Image image, SubImgCharMatcher subImgCharMatcher, Resolution resolution) {
        this.image = image;
        this.subImgCharMatcher = subImgCharMatcher;
        this.resolution = resolution;
        this.algorithmCache = AlgorithmCache.getInstance();
    }

    /**
     * This method generates the ASCII art from the image.
     * It pads the image, splits it into sub-images, calculates the brightness of each sub-image,
     * and gets the character that best represents the brightness of the sub-image.
     * @return char[][] - a 2D array of characters representing the ASCII art.
     */
    public char[][] run() {
        this.image = ImageModifier.padImage(image);

        double[][] imageBrightness = algorithmCache.getImageBrightness();

        if (imageBrightness.length != resolution.getCharsPerRow()){
            Image[][] imageFragments = ImageModifier.splitToSubImage(image, resolution.getCharsPerRow());
            imageBrightness = calculateImageBrightness(imageFragments);
        }

            char[][] asciiArt = new char[imageBrightness.length][imageBrightness[0].length];

        for (int i = 0; i < asciiArt.length; i++) {
            for (int j = 0; j < asciiArt[0].length; j++) {
                asciiArt[i][j] = subImgCharMatcher.getCharByImageBrightness(imageBrightness[i][j]);
            }
        }
        return asciiArt;
    }

    /**
     * Calculates the brightness of each sub-image.
     *
     * @param splitImage a 2D array of sub-images
     * @return a 2D array of brightness values for each sub-image
     */
    private double[][] calculateImageBrightness(Image[][] splitImage) {
        double[][] imageBrightness = new double[splitImage.length][splitImage[0].length];
        for (int i = 0; i < splitImage.length; i++) {
            for (int j = 0; j < splitImage[0].length; j++) {
                imageBrightness[i][j] = ImageModifier.calculateSubImageBrightness(splitImage[i][j]);
            }
        }
        algorithmCache.setImageBrightness(imageBrightness);
        return imageBrightness;
    }
}
