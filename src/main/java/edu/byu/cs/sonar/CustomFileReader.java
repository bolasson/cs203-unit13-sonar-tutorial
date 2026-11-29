package edu.byu.cs.sonar;

import java.io.File;
import java.io.FileNotFoundException;
import java.nio.charset.StandardCharsets;
import java.util.Locale;
import java.util.Objects;
import java.util.Scanner;
import java.util.function.Function;

/**
 * This is a class that will handle the file reading
 */
class CustomFileReader {
    /**
     * The path to the dictionary file
     */
    private final String path;

    /**
     * The sentence that will be constructed
     */
    private String newSentence;
    /**
     * The number of words read in by the scanner
     */
    private int count;

    /**
     * Constructor for our class
     *
     * @param fileName the file to be read in
     */
    CustomFileReader(final String fileName) {
        path = fileName;
        newSentence = "";
        count = 0;
    }

    /**
     * This will find how many words are in the text file provided
     *
     * @return how many words in the file
     */
    int howManyWordsInFile() throws FileNotFoundException {
        return withScanner(scanner -> {
            while (scanner.hasNext()) {
                scanner.next();
                count++;
            }
            return count;
        });
    }

    /**
     * This will return the word at the given index in the text file
     *
     * @param index which number word should be taken back
     * @return correct word
     */
    String returnThatWord(final int index) throws FileNotFoundException {
        return withScanner(scanner -> {
            String returnWord = "";
            for (int i = 0; i < index; i++) {
                if (!scanner.hasNext()) {
                    return "";
                }
                returnWord = scanner.next();
            }
            return returnWord;
        });
    }

    /**
     * This will search for a word that contains the same letter as the
     * one provided in the argument and return that word
     *
     * @param letter eventually will be the character we are looking for in the word
     */
    void findNewWord(final CharSequence letter) throws FileNotFoundException {
        withScanner(scanner -> {
            while (scanner.hasNext()) {
                final String word = scanner.next();
                if (word.contains(letter)) {
                    newSentence = newSentence + word + " ";
                    return null;
                }
            }
            return null;
        });
    }

    /**
     * This is a standard getter
     *
     * @return the sentence created by the reader
     */
    String getNewSentence() {
        return newSentence;
    }

    /**
     * This is standard setter
     *
     * @param betterSentence The new sentence for the reader
     */
    void setNewSentence(final String betterSentence) {
        newSentence = betterSentence;
    }

    /**
     * This is a private getter that returns the number of words read.
     *
     * @return the number of words in the dictionary
     */
    private int getCount() {
        return count;
    }

    /**
     * Runs an action with a scanner for this file, then closes the scanner.
     *
     * @param <T> the result type
     * @param action the operation to perform with the scanner
     * @return the result of the action
     * @throws FileNotFoundException if the file cannot be opened
     */
    private <T> T withScanner(final Function<Scanner, T> action) throws FileNotFoundException {
        try (Scanner scanner = new Scanner(new File(path), StandardCharsets.UTF_8.name()).useLocale(Locale.US)) {
            return action.apply(scanner);
        }
    }

    private String getPath() {
        return path;
    }

    /**
     * Returns a hash number so this data type can be used for
     * bucketing and stored in a Hash implementation like a
     * HashMap, HashTable, HashSet, etc.
     *
     * @return hashcode for this specific instance of a reader
     */
    @Override
    public int hashCode() {
        return Objects.hash(newSentence, count, path);
    }

    /**
     * Returns information: of the sentence this reader holds,
     * as well as the number of words in the dictionary from
     * which this reader reads.
     *
     * @return String for this specific instance of a reader
     */
    @Override
    public String toString() {
        return newSentence + " " + count;
    }

    /**
     * Checks if the object being processed is an
     * instance of this exact class. That includes
     * type and member variables.
     *
     * @param object data type sent to be processed
     * @return true or false based on the processed object
     */
    @Override
    public boolean equals(final Object object) {
        if (this == object) {
            return true;
        }
        if (object == null || object.getClass() != this.getClass()) {
            return false;
        }

        final CustomFileReader comparedReader = (CustomFileReader) object;

        if (!comparedReader.getNewSentence().equals(newSentence)) {
            return false;
        }

        if (comparedReader.getCount() != count) {
            return false;
        }

        return comparedReader.getPath().equals(path);
    }
}
