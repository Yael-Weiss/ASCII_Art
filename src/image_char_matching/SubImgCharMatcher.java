package image_char_matching;

import utils.MathUtils;

import java.util.ArrayList;
import java.util.Map;
import java.util.TreeMap;
import java.util.TreeSet;

/**
 * This class is responsible for matching a character to its brightness and to do all the calculations.
 * It uses a TreeMap to store the characters and their brightness.
 * It uses a RoundMethod to determine how to round the brightness.
 * It uses a minBrightness and maxBrightness values to normalize the brightness.
 */
public class SubImgCharMatcher {
    private TreeMap<Double, TreeSet<Character>> charToBrightnessMap;
    private double minBrightness;
    private double maxBrightness;
    private RoundMethod roundMethod;

    /**
     * constructor for the SubImgCharMatcher class.
     * It initializes the charToBrightnessMap and adds all the characters in the charset to it.
     * @param charset - the charset to be used.
     */
    public SubImgCharMatcher(char[] charset) {
        charToBrightnessMap = new TreeMap<>();
        for (char c : charset) {
            addChar(c);
        }
    }

    /**
     * This method gets brightness and returns the character that best represents the brightness.
     * @param brightness - the brightness of the image.
     * @return char - the character that best represents the brightness.
     */
    public char getCharByImageBrightness(double brightness) {
        //there is no option that ceilingKey or floorKey is null, because
        // we assume that there is at least one char in the charset
        Double ceilingKey = charToBrightnessMap.ceilingKey(brightness);
        Double floorKey = charToBrightnessMap.floorKey(brightness);
        double chosenBrightness;
        switch (roundMethod) {
            case RoundMethod.CEILING:
                chosenBrightness = ceilingKey != null ? ceilingKey : floorKey;
                break;
            case FLOOR:
                chosenBrightness = floorKey != null ? floorKey : ceilingKey;
                break;
            case ABSOLUTE:
            default:
                double ceilingDiff = ceilingKey != null ? Math.abs(brightness - ceilingKey) :
                        Double.MAX_VALUE;
                double floorDiff = floorKey != null ? Math.abs(brightness - floorKey) : Double.MAX_VALUE;
                chosenBrightness = (ceilingDiff < floorDiff) ? ceilingKey : floorKey;
                break;
        }

        TreeSet<Character> charSet = charToBrightnessMap.get(chosenBrightness);
        // charSet.first() returns the first element == lowest char in the set
        return charSet.first();
    }

    /**
     * This method adds a character to the charToBrightnessMap.
     * @param c - the character to be added.
     */
    public void addChar(char c) {
        double brightness = calculateCharBrightness(c);
        if (charToBrightnessMap.isEmpty()) {
            minBrightness = brightness;
            maxBrightness = brightness;
        }
        double normalizedBrightness = MathUtils.normalize(brightness, minBrightness, maxBrightness);
        TreeSet<Character> charSet = charToBrightnessMap.get(normalizedBrightness);
        if (charSet == null) {
            charSet = new TreeSet<>();
        }

        charSet.add(c);

        if (renormalizeIfNeededForAdd(brightness)) {
            normalizedBrightness = MathUtils.normalize(brightness, minBrightness, maxBrightness);
        }

        charToBrightnessMap.put(normalizedBrightness, charSet);
    }

    /**
     * This method removes a character from the charToBrightnessMap.
     * @param c - the character to be removed.
     */
    public void removeChar(char c) {
        for (Map.Entry<Double, TreeSet<Character>> entry : charToBrightnessMap.entrySet()) {
            TreeSet<Character> ts = entry.getValue();
            double brightness = entry.getKey();
            assert ts != null;

            if (ts.remove(c)) {
                if (ts.isEmpty()) {
                    charToBrightnessMap.remove(brightness);
                    renormalizeIfNeededForRemove(brightness);
                }
                break;
            }
        }
    }

    /**
     * This method gets all the characters in the charToBrightnessMap.
     * @return ArrayList<Character> - all the characters in the charToBrightnessMap.
     */
    public ArrayList<Character> getAllChars() {
        if (charToBrightnessMap.isEmpty()) {
            return new ArrayList<>();
        }

        ArrayList<Character> allChars = new ArrayList<>();
        for (TreeSet<Character> value : charToBrightnessMap.values()) {
            allChars.addAll(value);
        }
        return allChars;
    }

    /**
     * This method sets the roundMethod. It gives the option to choose between ABSOLUTE, CEILING and FLOOR.
     */
    public void setRoundMethod(RoundMethod roundMethod) {
        this.roundMethod = roundMethod;
    }

    // This method normalizes all the characters in the charToBrightnessMap.
    private void normalizeAllChars() {
        transformAllChars(true);
    }

    // This method denormalizes all the characters in the charToBrightnessMap.
    // In fact, it returns all the brightness values to their original values.
    private void denormalizeAllChars() {
        transformAllChars(false);
    }

    // This method transforms all the characters in the charToBrightnessMap.
    // It gives the option to choose between normalizing and denormalizing.
    private void transformAllChars(boolean normalize) {
        TreeMap<Double, TreeSet<Character>> newCharToBrightnessMap = new TreeMap<>();
        for (double brightness : charToBrightnessMap.keySet()) {
            double newBrightness = normalize ? MathUtils.normalize(brightness, minBrightness, maxBrightness) :
                    MathUtils.denormalize(brightness, minBrightness, maxBrightness);
            TreeSet<Character> tempTreeSet = charToBrightnessMap.get(brightness);
            newCharToBrightnessMap.put(newBrightness, tempTreeSet);
        }
        charToBrightnessMap = newCharToBrightnessMap;
    }

    // This method calculates the brightness of a character.
    private double calculateCharBrightness(char c) {
        boolean[][] charImg = CharConverter.convertToBoolArray(c);
        int trueCounter = 0;
        for (boolean[] booleansLine : charImg) {
            for (boolean value : booleansLine) {
                if (value) {
                    trueCounter++;
                }
            }
        }
        return MathUtils.normalize(trueCounter, 0, charImg.length * charImg[0].length);
    }

    private boolean renormalizeIfNeededForAdd(double brightness) {
        boolean shouldReNormalize = (brightness < minBrightness || brightness > maxBrightness);
        if (shouldReNormalize) {
            denormalizeAllChars();
            minBrightness = Math.min(minBrightness, brightness);
            maxBrightness = Math.max(maxBrightness, brightness);
            normalizeAllChars();
        }

        return shouldReNormalize;
    }

    private void renormalizeIfNeededForRemove(double brightness) {
        boolean shouldReNormalize = (brightness == minBrightness || brightness == maxBrightness);
        if (shouldReNormalize) {
            denormalizeAllChars();
            minBrightness = charToBrightnessMap.firstKey();
            maxBrightness = charToBrightnessMap.lastKey();
            normalizeAllChars();
        }
    }
}
