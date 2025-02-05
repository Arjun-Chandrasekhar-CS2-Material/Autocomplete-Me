package autocomplete;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;
import java.util.Comparator;

class PrefixLexicographicOrderComparatorTest {

    @Test
    void testCompareWithShortPrefixes() {
        Term term1 = new Term("apple", 100);
        Term term2 = new Term("apricot", 200);
        Term term3 = new Term("banana", 300);

        Comparator<Term> comparator = new PrefixLexicographicOrderComparator(2);

        // term1 and term2 have the same prefix of length 2
        assertEquals(0, comparator.compare(term1, term2), "term1 and term2 should be considered equal based on the first 2 characters.");

        // term1 and term3 differ within the first 2 characters
        assertTrue(comparator.compare(term1, term3) < 0, "term1 should come before term3 lexicographically based on the first 2 characters.");

        // term3 comes after term1 and term2 within the first 2 characters
        assertTrue(comparator.compare(term3, term1) > 0, "term3 should come after term1 lexicographically based on the first 2 characters.");
    }

    @Test
    void testCompareWithLongerPrefixes() {
        Term term1 = new Term("apple", 100);
        Term term2 = new Term("apricot", 200);

        Comparator<Term> comparator = new PrefixLexicographicOrderComparator(10);

        // term1 and term2 are compared fully since prefix length exceeds query length
        assertTrue(comparator.compare(term1, term2) < 0, "term1 should come before term2 when fully compared due to longer prefix.");
    }

    @Test
    void testCompareWithEdgeCases() {
        Term term1 = new Term("a", 100);
        Term term2 = new Term("abc", 200);
        Term term3 = new Term("", 300); // empty string query

        Comparator<Term> comparator = new PrefixLexicographicOrderComparator(2);

        // term1 and term2 are compared based on the first character
        assertTrue(comparator.compare(term1, term2) < 0, "term1 should come before term2 lexicographically based on the first 2 characters.");

        // term3 (empty query) comes before any non-empty query
        assertTrue(comparator.compare(term3, term1) < 0, "Empty query should come before any non-empty query lexicographically.");
    }

    @Test
    void testInvalidPrefixLength() {
        assertThrows(IllegalArgumentException.class, () -> new PrefixLexicographicOrderComparator(-1), "Constructor should throw IllegalArgumentException for negative prefixLength.");
    }
}
