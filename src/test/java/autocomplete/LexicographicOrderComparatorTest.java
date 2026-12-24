package autocomplete;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;
import java.util.Comparator;

class LexicographicOrderComparatorTest {

    @Test
    void testCompare() {
        Term term1 = new Term("apple", 100);
        Term term2 = new Term("banana", 200);

        Comparator<Term> comparator = new LexicographicOrderComparator();

        // term1 comes before term2 lexicographically
        assertTrue(comparator.compare(term1, term2) < 0, "term1 should come before term2 lexicographically.");

        // term2 comes after term1 lexicographically
        assertTrue(comparator.compare(term2, term1) > 0, "term2 should come after term1 lexicographically.");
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
