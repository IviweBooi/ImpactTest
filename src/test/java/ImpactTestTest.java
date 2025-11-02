import org.junit.Test;
import static org.junit.Assert.*;
import java.util.*;

public class ImpactTestTest {
    private ImpactTest summarizer = new ImpactTest();

    @Test
    public void testCollectValidInput() {
        String input = "1,3,6,7,8,12,13,14,15,21,22,23,24,31";
        Collection<Integer> expected = Arrays.asList(1, 3, 6, 7, 8, 12, 13, 14, 15, 21, 22, 23, 24, 31);
        Collection<Integer> result = summarizer.collect(input);
        assertNotNull("Collection should not be null", result);
        assertEquals("Collection size should match", expected.size(), result.size());
        assertTrue("Collections should contain the same elements", result.containsAll(expected));
    }

    @Test
    public void testCollectEmptyInput() {
        String input = "";
        Collection<Integer> result = summarizer.collect(input);
        assertNotNull("Collection should not be null for empty input", result);
        assertTrue("Collection should be empty", result.isEmpty());
    }

    @Test
    public void testCollectInvalidInput() {
        String input = "1,2,a,4";
        Collection<Integer> result = summarizer.collect(input);
        assertNull("Should return null for invalid input", result);
    }

    @Test
    public void testSummarizeCollectionSample() {
        Collection<Integer> input = Arrays.asList(1, 3, 6, 7, 8, 12, 13, 14, 15, 21, 22, 23, 24, 31);
        String expected = "1, 3, 6-8, 12-15, 21-24, 31";
        String result = summarizer.summarizeCollection(input);
        assertEquals("Should match the sample output", expected, result);
    }

    @Test
    public void testSummarizeCollectionEmpty() {
        Collection<Integer> input = new ArrayList<>();
        String result = summarizer.summarizeCollection(input);
        assertEquals("Should return empty string for empty collection", "", result);
    }

    @Test
    public void testSummarizeCollectionNull() {
        String result = summarizer.summarizeCollection(null);
        assertEquals("Should return empty string for null input", "", result);
    }

    @Test
    public void testSummarizeCollectionSingleNumber() {
        Collection<Integer> input = Collections.singletonList(1);
        String result = summarizer.summarizeCollection(input);
        assertEquals("Should handle single number correctly", "1", result);
    }

    @Test
    public void testSummarizeCollectionUnsorted() {
        Collection<Integer> input = Arrays.asList(8, 6, 7, 1, 3);
        String expected = "1, 3, 6-8";
        String result = summarizer.summarizeCollection(input);
        assertEquals("Should handle unsorted input correctly", expected, result);
    }

    @Test
    public void testSummarizeCollectionDuplicates() {
        Collection<Integer> input = Arrays.asList(1, 1, 2, 3, 3, 4);
        String expected = "1-4";
        String result = summarizer.summarizeCollection(input);
        assertEquals("Should handle duplicate numbers correctly", expected, result);
    }

    @Test
    public void testSummarizeCollectionNegativeNumbers() {
        Collection<Integer> input = Arrays.asList(-3, -2, -1, 0, 1, 2);
        String expected = "-3-2";
        String result = summarizer.summarizeCollection(input);
        assertEquals("Should handle negative numbers correctly", expected, result);
    }
}