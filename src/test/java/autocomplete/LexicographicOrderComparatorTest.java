package autocomplete;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;
import java.util.Comparator;

class LexicographicOrderComparatorTest {

    @Test
    void testCompare() {
        Term term1 = new Term("apple", 100);
        Term term2 = new Term("banana", 200);
        Term term3 = new Term("berry", 300);
        Term term4 = new Term("cherry", 400);

        Comparator<Term> comparator = new LexicographicOrderComparator();

        // term1 comes before term2 lexicographically
        assertTrue(comparator.compare(term1, term2) < 0, "term1 should come before term2 lexicographically.");

        // term2 comes after term1 lexicographically
        assertTrue(comparator.compare(term2, term1) > 0, "term2 should come after term1 lexicographically.");

        assertTrue(comparator.compare(term2, term3) < 0, "banana should come before berry lexicographically.");
        assertTrue(comparator.compare(term3, term2) > 0, "berry should come after banana lexicographically.");
        assertTrue(comparator.compare(term3, term4) < 0, "berry should come before cherry lexicographically.");
    }

    @Test
    void testCaseSensitivity() {
        Term term1 = new Term("Apple", 100);
        Term term2 = new Term("apple", 200);
        Term term3 = new Term("Banana", 300);

        Comparator<Term> comparator = new LexicographicOrderComparator();

        // "Apple" comes before "apple" lexicographically due to ASCII values
        assertTrue(comparator.compare(term1, term2) < 0, "Capitalized query should come before lowercase query lexicographically.");
        assertTrue(comparator.compare(term1, term3) < 0, "Capitalized queries should use lexicographic ordering.");
        assertTrue(comparator.compare(term3, term2) < 0, "Capitalized and lowercase queries should use their normal character ordering.");
    }
}
