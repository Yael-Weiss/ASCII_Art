package ascii_art;

/**
 * Singleton class to cache algorithm data.
 */
public class AlgorithmCache {
    private static AlgorithmCache instance = null;
    private double[][] imageBrightness;

    /**
     * Private constructor to prevent instantiation.
     */
    private AlgorithmCache() {
        this.imageBrightness = new double[0][0];
    }

    /**
     * Returns the singleton instance of AlgorithmCache.
     *
     * @return the singleton instance of AlgorithmCache
     */
    public static AlgorithmCache getInstance() {
        if (instance == null) {
            instance = new AlgorithmCache();
        }
        return instance;
    }

    /**
     * Gets the cached image brightness data.
     *
     * @return a 2D array of image brightness values
     */
    public double[][] getImageBrightness() {
        return imageBrightness;
    }

    /**
     * Sets the cached image brightness data.
     *
     * @param imageBrightness a 2D array of image brightness values
     */
    public void setImageBrightness(double[][] imageBrightness) {
        this.imageBrightness = imageBrightness;
    }
}
