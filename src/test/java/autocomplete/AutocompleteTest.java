package autocomplete;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.Comparator;

class AutocompleteTest {

    private Autocomplete autocomplete;

    @BeforeEach
    void setUp() {
        Term[] terms = {
            new Term("apple", 100),
            new Term("apricot", 200),
            new Term("banana", 150),
            new Term("apocalypse", 300),
            new Term("apricity", 50),
            new Term("cherry", 400)
        };
        autocomplete = new Autocomplete(terms);
    }

    @Test
    void testAllMatchesWithExistingPrefix() {
        Term[] matches = autocomplete.allMatches("ap");

        assertEquals(4, matches.length, "There should be 4 matches for prefix 'ap'.");
        assertEquals("apocalypse", matches[0].getQuery(), "The first match should be 'apocalypse' with the highest weight.");
        assertEquals("apricot", matches[1].getQuery(), "The second match should be 'apricot'.");
        assertEquals("apple", matches[2].getQuery(), "The third match should be 'apple'.");
        assertEquals("apricity", matches[3].getQuery(), "The fourth match should be 'apricity' with the lowest weight.");
    }

    @Test
    void testAllMatchesWithNarrowerPrefixes() {
        Term[] aprMatches = autocomplete.allMatches("apr");

        assertEquals(2, aprMatches.length, "There should be 2 matches for prefix 'apr'.");
        assertEquals("apricot", aprMatches[0].getQuery(), "The higher-weight apricot term should come first.");
        assertEquals("apricity", aprMatches[1].getQuery(), "The lower-weight apricity term should come second.");

        Term[] appMatches = autocomplete.allMatches("app");

        assertEquals(1, appMatches.length, "There should be 1 match for prefix 'app'.");
        assertEquals("apple", appMatches[0].getQuery(), "The sole app prefix match should be apple.");
    }

    @Test
    void testAllMatchesWithNoMatches() {
        Term[] matches = autocomplete.allMatches("zebra");

        assertEquals(0, matches.length, "There should be no matches for prefix 'zebra'.");
    }

    @Test
    void testAllMatchesWithEmptyPrefix() {
        Term[] matches = autocomplete.allMatches("");

        assertEquals(6, matches.length, "An empty prefix should match all terms.");
        assertEquals("cherry", matches[0].getQuery(), "The first match should be 'cherry' with the highest weight.");
        assertEquals("apocalypse", matches[1].getQuery(), "The second match should be 'apocalypse'.");
        assertEquals("apricot", matches[2].getQuery(), "The third match should be 'apricot'.");
        assertEquals("banana", matches[3].getQuery(), "The fourth match should be 'banana'.");
        assertEquals("apple", matches[4].getQuery(), "The fifth match should be 'apple'.");
        assertEquals("apricity", matches[5].getQuery(), "The sixth match should be 'apricity'.");
    }

    @Test
    void testConstructorSortsTermsLexicographically() {
        Term[] terms = {
            new Term("cherry", 400),
            new Term("banana", 150),
            new Term("apple", 100)
        };
        Autocomplete customAutocomplete = new Autocomplete(terms);

        Term[] sortedTerms = customAutocomplete.getTerms(); // Assume there's a getter for testing purposes

        assertEquals("apple", sortedTerms[0].getQuery(), "Terms should be sorted lexicographically. 'apple' should be first.");
        assertEquals("banana", sortedTerms[1].getQuery(), "Terms should be sorted lexicographically. 'banana' should be second.");
        assertEquals("cherry", sortedTerms[2].getQuery(), "Terms should be sorted lexicographically. 'cherry' should be third.");
        assertEquals(3, sortedTerms.length, "The constructor should preserve all terms while sorting.");
    }

    @Test
    void testNullPrefixThrowsException() {
        assertThrows(NullPointerException.class, () -> autocomplete.allMatches(null), "Should throw NullPointerException for null prefix.");
    }

    @Test
    void testConstructorWithNullArrayThrowsException() {
        assertThrows(NullPointerException.class, () -> new Autocomplete(null), "Should throw NullPointerException for null argument.");
    }

    @Test
    void testConstructorWithNullEntryThrowsException() {
        Term[] terms = {
            new Term("apple", 100),
            null,
            new Term("banana", 150)
        };
        assertThrows(NullPointerException.class, () -> new Autocomplete(terms), "Should throw NullPointerException for null entries in array.");
    }
}
