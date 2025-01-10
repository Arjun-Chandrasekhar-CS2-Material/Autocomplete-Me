package autocomplete;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;
import java.util.Comparator;

class LexicographicOrderComparatorTest {

    @Test
    void testCompare() {
        Term term1 = new Term("apple", 100);
        Term term2 = new Term("banana", 200);
        Term term3 = new Term("apple", 300);

        Comparator<Term> comparator = new LexicographicOrderComparator();

        // term1 comes before term2 lexicographically
        assertTrue(comparator.compare(term1, term2) < 0, "term1 should come before term2 lexicographically.");

        // term2 comes after term1 lexicographically
        assertTrue(comparator.compare(term2, term1) > 0, "term2 should come after term1 lexicographically.");

        // term1 and term3 have the same query
        assertEquals(0, comparator.compare(term1, term3), "term1 and term3 have identical query fields, so they are equivalent for sorting purposes.");
    }

    @Test
    void testEdgeCases() {
        Term term1 = new Term("", 100); // empty string query
        Term term2 = new Term("a", 200); // single character query
        Term term3 = new Term("aa", 300); // longer string query

        Comparator<Term> comparator = new LexicographicOrderComparator();

        // Empty string comes before any non-empty string
        assertTrue(comparator.compare(term1, term2) < 0, "Empty query should come before any non-empty query lexicographically.");

        // Single character comes before a longer string starting with the same character
        assertTrue(comparator.compare(term2, term3) < 0, "Shorter string should come before longer string starting with the same characters.");

        // Longer string comes after a shorter string with the same prefix
        assertTrue(comparator.compare(term3, term2) > 0, "Longer string should come after shorter string with the same prefix.");
    }

    @Test
    void testCaseSensitivity() {
        Term term1 = new Term("Apple", 100);
        Term term2 = new Term("apple", 200);

        Comparator<Term> comparator = new LexicographicOrderComparator();

        // "Apple" comes before "apple" lexicographically due to ASCII values
        assertTrue(comparator.compare(term1, term2) < 0, "Capitalized query should come before lowercase query lexicographically.");
    }
}
