package autocomplete;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;
import java.util.Comparator;

class DescendingWeightOrderComparatorTest {

    @Test
    void testCompare() {
        Term term1 = new Term("apple", 100);
        Term term2 = new Term("banana", 200);
        Term term3 = new Term("cherry", 100);

        Comparator<Term> comparator = new DescendingWeightOrderComparator();

        // term2 has higher weight than term1
        assertTrue(comparator.compare(term1, term2) > 0, "term2 should come before term1 because it has higher weight.");

        // term1 has same weight as term3
        assertEquals(0, comparator.compare(term1, term3), "term1 and term3 have the same weight, so they are equivalent for sorting purposes.");

        // term1 has higher weight than term2
        assertTrue(comparator.compare(term2, term1) < 0, "term1 should come after term2 because it has lower weight.");
    }

    @Test
    void testEdgeCases() {
        Term term1 = new Term("alpha", Long.MAX_VALUE);
        Term term2 = new Term("beta", Long.MIN_VALUE);

        Comparator<Term> comparator = new DescendingWeightOrderComparator();

        // term1 has the maximum possible weight
        assertTrue(comparator.compare(term1, term2) < 0, "term1 should come before term2 because it has the maximum possible weight.");

        // term2 has the minimum possible weight
        assertTrue(comparator.compare(term2, term1) > 0, "term2 should come after term1 because it has the minimum possible weight.");
    }
}
