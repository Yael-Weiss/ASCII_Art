package image;

import utils.MathUtils;

import java.awt.*;

/**
 * This class is responsible for modifying the image.
 * It pads the image, splits it into sub-images, and calculates the brightness of each sub-image.
 */
public final class ImageModifier {
    private static final int MAX_RGB_VALUE = 255;
    private static final int MIN_RGB_VALUE = 0;
    private static final double RED_FACTOR = 0.2126;
    private static final double GREEN_FACTOR = 0.7152;
    private static final double BLUE_FACTOR = 0.0722;
    private static final int HALF = 2;

    /**
     * This method pads the image to make its dimensions a power of 2.
     *
     * @param image - the image to be padded.
     * @return Image - the padded image.
     */
    public static Image padImage(Image image) {
        int imgHeight = image.getHeight();
        int imgWidth = image.getWidth();
        int newHeight = imgHeight;
        int newWidth = imgWidth;
        int heightDiff = 0;
        int widthDiff = 0;

        if (!MathUtils.isPowerOf2(imgHeight)) {
            newHeight = MathUtils.closetPowerOf2(imgHeight);
            heightDiff = (newHeight - imgHeight) / HALF;
        }
        if (!MathUtils.isPowerOf2(imgWidth)) {
            newWidth = MathUtils.closetPowerOf2(imgWidth);
            widthDiff = (newWidth - imgWidth) / HALF;
        }

        Color[][] newImage = new Color[newHeight][newWidth];
        for (int i = 0; i < newHeight; i++) {
            for (int j = 0; j < newWidth; j++) {
                if (
                        i < heightDiff || j < widthDiff ||
                                i >= newHeight - heightDiff || j >= newWidth - widthDiff
                ) {
                    newImage[i][j] = Color.WHITE;
                } else {
                    newImage[i][j] = image.getPixel(i - heightDiff, j - widthDiff);
                }
            }
        }
        return new Image(newImage, newWidth, newHeight);
    }

    /**
     * This method splits the image into sub-images.
     *
     * @param image      - the image to be split.
     * @param resolution - the resolution of the image.
     * @return Image[][] - a 2D array of sub-images.
     */
    public static Image[][] splitToSubImage(Image image, int resolution) {
        int imgHeight = image.getHeight();
        int imgWidth = image.getWidth();
        int subImageSize = imgWidth / resolution;
        int subImagesPerRow = imgWidth / subImageSize;
        int subImagesPerColum = imgHeight / subImageSize;
        Image[][] splitImage = new Image[subImagesPerColum][subImagesPerRow];
        for (int i = 0; i < subImagesPerColum; i++) {
            for (int j = 0; j < subImagesPerRow; j++) {
                splitImage[i][j] = getSubImage(image, i, j, subImageSize);
            }
        }
        return splitImage;
    }

    /**
     * This method gets a image and indexes of a sub-image and returns the sub-image (as an image).
     *
     * @param image        - the image to get the sub-image from.
     * @param rowOffset    - the row offset of the sub-image.
     * @param columnOffset - the column offset of the sub-image.
     * @param subImageSize - the size of the sub-image.
     * @return Image - the sub-image.
     */
    public static Image getSubImage(Image image, int rowOffset, int columnOffset, int subImageSize) {
        Color[][] subImage = new Color[subImageSize][subImageSize];

        for (int i = 0; i < subImageSize; i++) {
            for (int j = 0; j < subImageSize; j++) {
                subImage[i][j] = image.getPixel(rowOffset * subImageSize + i,
                        columnOffset * subImageSize + j);
            }
        }

        return new Image(subImage, subImageSize, subImageSize);
    }

    /**
     * This method calculates the brightness of a sub-image.
     *
     * @param subImage - the sub-image to calculate the brightness of.
     * @return double - the brightness of the sub-image.
     */
    public static double calculateSubImageBrightness(Image subImage) {
        int height = subImage.getHeight();
        int width = subImage.getWidth();
        double sumAllGreys = 0;
        for (int i = 0; i < height; i++) {
            for (int j = 0; j < width; j++) {
                Color color = subImage.getPixel(i, j);
                if (color == null) {
                    continue;
                }
                // Using the formula for calculating greyPixel from RGB values.
                sumAllGreys += (color.getRed() * RED_FACTOR + color.getGreen() * GREEN_FACTOR
                        + color.getBlue() * BLUE_FACTOR);
            }
        }
        return MathUtils.normalize((sumAllGreys / (height * width)), MIN_RGB_VALUE, MAX_RGB_VALUE);
    }

}
