package autocomplete;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;
import java.util.Comparator;

class BinarySearchDeluxeTest {

    @Test
    void testFirstIndexOf() {
        Term[] terms = {
            new Term("apple", 100),
            new Term("apple", 200),
            new Term("banana", 300),
            new Term("cherry", 400)
        };

        Comparator<Term> comparator = new LexicographicOrderComparator();

        // First occurrence of "apple"
        assertEquals(0, BinarySearchDeluxe.firstIndexOf(terms, new Term("apple", 0), comparator), "First index of 'apple' should be 0.");

        // First occurrence of "banana"
        assertEquals(2, BinarySearchDeluxe.firstIndexOf(terms, new Term("banana", 0), comparator), "First index of 'banana' should be 2.");

        // Misses before, between, and after the represented keys
        assertEquals(-1, BinarySearchDeluxe.firstIndexOf(terms, new Term("aardvark", 0), comparator), "No match for 'aardvark', should return -1.");
        assertEquals(-1, BinarySearchDeluxe.firstIndexOf(terms, new Term("apricot", 0), comparator), "No match for 'apricot', should return -1.");
        assertEquals(-1, BinarySearchDeluxe.firstIndexOf(terms, new Term("date", 0), comparator), "No match for 'date', should return -1.");
    }

    @Test
    void testLastIndexOf() {
        Term[] terms = {
            new Term("apple", 100),
            new Term("apple", 200),
            new Term("banana", 300),
            new Term("cherry", 400)
        };

        Comparator<Term> comparator = new LexicographicOrderComparator();

        // Last occurrence of "apple"
        assertEquals(1, BinarySearchDeluxe.lastIndexOf(terms, new Term("apple", 0), comparator), "Last index of 'apple' should be 1.");

        // Last occurrence of "banana"
        assertEquals(2, BinarySearchDeluxe.lastIndexOf(terms, new Term("banana", 0), comparator), "Last index of 'banana' should be 2.");

        // Misses before, between, and after the represented keys
        assertEquals(-1, BinarySearchDeluxe.lastIndexOf(terms, new Term("aardvark", 0), comparator), "No match for 'aardvark', should return -1.");
        assertEquals(-1, BinarySearchDeluxe.lastIndexOf(terms, new Term("apricot", 0), comparator), "No match for 'apricot', should return -1.");
        assertEquals(-1, BinarySearchDeluxe.lastIndexOf(terms, new Term("date", 0), comparator), "No match for 'date', should return -1.");
    }

    @Test
    void testSortKeys() {
        Term[] terms = {
            new Term("apple", 10),
            new Term("cherry", 30),
            new Term("banana", 20),
            new Term("grape", 70),
            new Term("date", 40),
            new Term("elderberry", 50)
        };

        Comparator<Term> comparator = new LexicographicOrderComparator();

        BinarySearchDeluxe.sortKeys(terms, comparator);

        // Check if the array is sorted correctly
        assertEquals("apple", terms[0].getQuery(), "First term should be 'apple'");
        assertEquals("banana", terms[1].getQuery(), "Second term should be 'banana'");
        assertEquals("cherry", terms[2].getQuery(), "Third term should be 'cherry'");
        assertEquals("date", terms[3].getQuery(), "Fourth term should be 'date'");
        assertEquals("elderberry", terms[4].getQuery(), "Fifth term should be 'elderberry'");
        assertEquals("grape", terms[5].getQuery(), "Sixth term should be 'grape'");
    }

    @Test
    void testNullArguments() {
        Term[] terms = {
            new Term("apple", 100),
            new Term("banana", 200)
        };

        Comparator<Term> comparator = new LexicographicOrderComparator();

        assertThrows(NullPointerException.class, () -> BinarySearchDeluxe.firstIndexOf(null, new Term("apple", 0), comparator), "Should throw NullPointerException for null array.");
        assertThrows(NullPointerException.class, () -> BinarySearchDeluxe.firstIndexOf(terms, null, comparator), "Should throw NullPointerException for null key.");
        assertThrows(NullPointerException.class, () -> BinarySearchDeluxe.firstIndexOf(terms, new Term("apple", 0), null), "Should throw NullPointerException for null comparator.");

        assertThrows(NullPointerException.class, () -> BinarySearchDeluxe.lastIndexOf(null, new Term("apple", 0), comparator), "Should throw NullPointerException for null array.");
        assertThrows(NullPointerException.class, () -> BinarySearchDeluxe.lastIndexOf(terms, null, comparator), "Should throw NullPointerException for null key.");
        assertThrows(NullPointerException.class, () -> BinarySearchDeluxe.lastIndexOf(terms, new Term("apple", 0), null), "Should throw NullPointerException for null comparator.");

        assertThrows(NullPointerException.class, () -> BinarySearchDeluxe.sortKeys(null, comparator), "Should throw NullPointerException for null array.");
        assertThrows(NullPointerException.class, () -> BinarySearchDeluxe.sortKeys(terms, null), "Should throw NullPointerException for null comparator.");
    }

    @Test
    void testEmptyArray() {
        Term[] terms = {};
        Comparator<Term> comparator = new LexicographicOrderComparator();

        assertEquals(-1, BinarySearchDeluxe.firstIndexOf(terms, new Term("apple", 0), comparator), "Empty array should return -1 for firstIndexOf.");
        assertEquals(-1, BinarySearchDeluxe.lastIndexOf(terms, new Term("apple", 0), comparator), "Empty array should return -1 for lastIndexOf.");
    }
}
