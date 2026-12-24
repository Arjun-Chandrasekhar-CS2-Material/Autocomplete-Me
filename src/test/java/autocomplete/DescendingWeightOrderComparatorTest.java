package autocomplete;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;
import java.util.Comparator;

class DescendingWeightOrderComparatorTest {

    @Test
    void testCompare() {
        Term term1 = new Term("apple", 100);
        Term term2 = new Term("banana", 200);
        Term term3 = new Term("cherry", 300);
        Term term4 = new Term("date", 50);

        Comparator<Term> comparator = new DescendingWeightOrderComparator();

        // term2 has higher weight than term1
        assertTrue(comparator.compare(term1, term2) > 0, "term2 should come before term1 because it has higher weight.");

        // term3 has higher weight than term2
        assertTrue(comparator.compare(term2, term3) > 0, "term3 should come before term2 because it has higher weight.");

        // Lower-weight terms sort after higher-weight terms in both directions.
        assertTrue(comparator.compare(term2, term1) < 0, "term1 should come after term2 because it has lower weight.");
        assertTrue(comparator.compare(term4, term1) > 0, "term1 should come before term4 because it has higher weight.");
        assertTrue(comparator.compare(term1, term4) < 0, "term4 should come after term1 because it has lower weight.");
    }

    @Test
    void testEdgeCases() {
        Term term1 = new Term("alpha", Long.MAX_VALUE);
        Term term2 = new Term("beta", 0);

        Comparator<Term> comparator = new DescendingWeightOrderComparator();

        // term1 has the maximum possible weight
        assertTrue(comparator.compare(term1, term2) < 0, "term1 should come before term2 because it has the maximum possible weight.");

        // term2 has a lower weight than term1
        assertTrue(comparator.compare(term2, term1) > 0, "term2 should come after term1 because it has lower weight.");
    }
}
