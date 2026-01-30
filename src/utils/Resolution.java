package utils;

/**
 * The `Resolution` class represents the resolution settings with a specific number of characters per row.
 */
public class Resolution {
    private int charsPerRow;
    private int maxCharsPerRow = 0;
    private int minCharsPerRow = 0;

    /**
     * Constructs a `Resolution` object with the specified number of characters per row.
     *
     * @param charsPerRow the number of characters per row
     */
    public Resolution(int charsPerRow) {
        this.charsPerRow = charsPerRow;
    }

    /**
     * Returns the number of characters per row.
     *
     * @return the number of characters per row
     */
    public int getCharsPerRow() {
        return charsPerRow;
    }

    /**
     * Sets the number of characters per row if it is within the allowed range.
     *
     * @param charsPerRow the number of characters per row to set
     * @return `true` if the value is within the allowed range and was set, `false` otherwise
     */
    public boolean setCharsPerRow(int charsPerRow) {
        if (charsPerRow > maxCharsPerRow || charsPerRow < minCharsPerRow) {
            return false;
        }
        this.charsPerRow = charsPerRow;
        return true;
    }

    /**
     * Sets the maximum number of characters per row.
     *
     * @param maxCharsPerRow the maximum number of characters per row to set
     */
    public void setMaxCharsPerRow(int maxCharsPerRow) {
        this.maxCharsPerRow = maxCharsPerRow;
    }

    /**
     * Sets the minimum number of characters per row.
     *
     * @param minCharsPerRow the minimum number of characters per row to set
     */
    public void setMinCharsPerRow(int minCharsPerRow) {
        this.minCharsPerRow = minCharsPerRow;
    }
}
