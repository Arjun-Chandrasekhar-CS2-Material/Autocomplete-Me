package autocomplete;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class TermTest {

    @Test
    void testConstructorAndGetters() {
        Term term = new Term("example", 12345);

        assertEquals("example", term.getQuery(), "Query getter should return the correct value.");
        assertEquals(12345, term.getWeight(), "Weight getter should return the correct value.");

        Term anotherTerm = new Term("autocomplete", 987654321);
        assertEquals("autocomplete", anotherTerm.getQuery(), "Query getter should work for another normal term.");
        assertEquals(987654321, anotherTerm.getWeight(), "Weight getter should work for another normal term.");
    }

    @Test
    void testToString() {
        Term term = new Term("example", 12345);
        String expected = "12345\texample";
        assertEquals(expected, term.toString(), "toString method should return the correct format.");

        Term anotherTerm = new Term("autocomplete", 7);
        assertEquals("7\tautocomplete", anotherTerm.toString(), "toString method should use the same format for another normal term.");
    }

    @Test
    void testInvalidConstructorArguments() {
        assertThrows(NullPointerException.class, () -> new Term(null, 12345), "Constructor should throw NullPointerException for null query.");
        assertThrows(IllegalArgumentException.class, () -> new Term("example", -1), "Constructor should throw IllegalArgumentException for negative weight.");
        assertThrows(IllegalArgumentException.class, () -> new Term("another-example", -999), "Constructor should reject multiple negative weights.");
    }
}
