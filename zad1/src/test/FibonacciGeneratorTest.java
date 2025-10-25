package test;

import main.FibonacciGenerator;
import main.InvalidInputException;
import org.junit.jupiter.api.Test;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class FibonacciGeneratorTest {

    private final FibonacciGenerator generator = new FibonacciGenerator();

    @Test
    void testGenerate_FirstFiveNumbers() throws InvalidInputException {
        List<Long> result = generator.generate(5);
        assertEquals(List.of(0L, 1L, 1L, 2L, 3L), result);
    }

    @Test
    void testGenerate_SingleElement() throws InvalidInputException {
        List<Long> result = generator.generate(1);
        assertEquals(List.of(0L), result);
    }

    @Test
    void testGenerate_MaxAllowedValue() throws InvalidInputException {
        List<Long> result = generator.generate(93);
        assertEquals(93, result.size());
    }

    @Test
    void testGenerate_ZeroInput_ThrowsException() {
        assertThrows(InvalidInputException.class, () -> generator.generate(0));
    }

    @Test
    void testGenerate_NegativeInput_ThrowsException() {
        assertThrows(InvalidInputException.class, () -> generator.generate(-10));
    }

    @Test
    void testGenerate_OverflowInput_ThrowsException() {
        assertThrows(InvalidInputException.class, () -> generator.generate(100));
    }

    @Test
    void testImmutability() throws InvalidInputException {
        List<Long> result = generator.generate(5);
        assertThrows(UnsupportedOperationException.class, () -> result.add(10L));
    }
}
