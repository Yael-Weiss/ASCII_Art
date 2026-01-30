package utils;

/**
 * Utility class for mathematical operations.
 */
public final class MathUtils {

    /**
     * Normalizes a value within a given range.
     *
     * @param value the value to normalize
     * @param min the minimum value of the range
     * @param max the maximum value of the range
     * @return the normalized value
     */
    public static double normalize(double value, double min, double max) {
        if (min == max) return value;
        return (value - min) / (max - min);
    }

    /**
     * Denormalizes a value within a given range.
     *
     * @param value the value to denormalize
     * @param min the minimum value of the range
     * @param max the maximum value of the range
     * @return the denormalized value
     */
    public static double denormalize(double value, double min, double max) {
        return value * (max - min) + min;
    }

    /**
     * Checks if a number is a power of 2.
     *
     * @param n the number to check
     * @return true if the number is a power of 2, false otherwise
     */
    public static boolean isPowerOf2(int n) {
        if (n <= 0) return false;
        return Integer.bitCount(n) == 1;
    }

    /**
     * Finds the closest power of 2 greater than or equal to the given number.
     *
     * @param n the number to check
     * @return the closest power of 2 greater than or equal to the given number
     */
    public static int closetPowerOf2(int n) {
        if (n <= 0) return 0;
        return Integer.highestOneBit(n) * 2;
    }
}
