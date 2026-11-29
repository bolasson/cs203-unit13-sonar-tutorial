package edu.byu.cs.sonar;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.FileNotFoundException;

import static org.junit.jupiter.api.Assertions.*;

class CustomFileReaderTest {

    private CustomFileReader sut;

    @BeforeEach
    void setUp() {
        sut = new CustomFileReader("readMe1.txt");
    }

    @Test
    void testHowManyWordsInFile() throws FileNotFoundException {
        assertEquals(4, sut.howManyWordsInFile(), "There should be 4 words in readMe1.txt");
        assertEquals(8, sut.howManyWordsInFile(), "A second read should continue the cumulative count");
    }

    @Test
    void testReturnThatWord() throws FileNotFoundException {
        assertEquals("I", sut.returnThatWord(1), "The first word should be I in readMe1.txt");
        assertEquals("Science!", sut.returnThatWord(4), "The fourth word should be Science!");
        assertEquals("", sut.returnThatWord(0), "A non-positive index should return an empty string");
        assertEquals("", sut.returnThatWord(10), "An index past the end should return an empty string");
    }

    @Test
    void testFindNewWord() throws FileNotFoundException {
        sut.findNewWord("C");
        assertEquals("Computer ", sut.getNewSentence(), "Computer should be found when C queried");

        sut.findNewWord("Z");
        assertEquals("Computer ", sut.getNewSentence(), "No word should be appended when there is no match");
    }

    @Test
    void testGetNewSentence() {
        assertEquals("", sut.getNewSentence(), "New sentence should be empty initially");
    }

    @Test
    void setNewSentence() {
        String betterSentence = "New Sentence.";
        sut.setNewSentence(betterSentence);
        assertEquals(betterSentence, sut.getNewSentence());
    }

    @Test
    void missingFileThrowsFileNotFoundException() {
        final CustomFileReader missing = new CustomFileReader("missing-file.txt");
        assertThrows(FileNotFoundException.class, missing::howManyWordsInFile);
        assertThrows(FileNotFoundException.class, () -> missing.returnThatWord(1));
        assertThrows(FileNotFoundException.class, () -> missing.findNewWord("x"));
    }

    @Test
    void equalsAndHashCodeUseReaderState() throws FileNotFoundException {
        final CustomFileReader same = new CustomFileReader("readMe1.txt");
        assertEquals(sut, sut);
        assertNotEquals(sut, null);
        assertNotEquals(sut, "reader");
        assertEquals(sut, same);
        assertEquals(sut.hashCode(), same.hashCode());

        same.setNewSentence("different");
        assertNotEquals(sut, same);
        same.setNewSentence("");
        same.howManyWordsInFile();
        assertNotEquals(sut, same);
        assertNotEquals(sut, new CustomFileReader("readMe2.txt"));
    }

    @Test
    void toStringIncludesSentenceAndCount() throws FileNotFoundException {
        sut.howManyWordsInFile();
        assertEquals(" 4", sut.toString());
        sut.setNewSentence("Hello");
        assertEquals("Hello 4", sut.toString());
    }
}
