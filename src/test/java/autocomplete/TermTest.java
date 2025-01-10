package autocomplete;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class TermTest {

    @Test
    void testConstructorAndGetters() {
        String query = "example";
        long weight = 12345;
        Term term = new Term(query, weight);

        assertEquals(query, term.getQuery(), "Query getter should return the correct value.");
        assertEquals(weight, term.getWeight(), "Weight getter should return the correct value.");
    }

    @Test
    void testToString() {
        String query = "example";
        long weight = 12345;
        Term term = new Term(query, weight);

        String expected = weight + "\t" + query;
        assertEquals(expected, term.toString(), "toString method should return the correct format.");
    }

    @Test
    void testInvalidConstructorArguments() {
        assertThrows(NullPointerException.class, () -> new Term(null, 12345), "Constructor should throw NullPointerException for null query.");
        assertThrows(IllegalArgumentException.class, () -> new Term("example", -1), "Constructor should throw IllegalArgumentException for negative weight.");
    }
}
