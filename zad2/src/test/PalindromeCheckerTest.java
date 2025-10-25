package test;

import main.InvalidInputException;
import main.PalindromeChecker;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class PalindromeCheckerTest {

    private final PalindromeChecker checker = new PalindromeChecker();

    @Test
    void testPositivePalindrome() throws InvalidInputException {
        assertTrue(checker.isPalindrome(12321));
    }

    @Test
    void testNotPalindrome() throws InvalidInputException {
        assertFalse(checker.isPalindrome(12345));
    }

    @Test
    void testSingleDigitIsPalindrome() throws InvalidInputException {
        assertTrue(checker.isPalindrome(7));
    }

    @Test
    void testNumberWithZeroInMiddle() throws InvalidInputException {
        assertTrue(checker.isPalindrome(10501));
    }

    @Test
    void testNegativeNumberThrowsException() {
        assertThrows(InvalidInputException.class, () -> checker.isPalindrome(-121));
    }

    @Test
    void testOverflowNumberThrowsException() {
        // Вызовет переполнение reversed при вычислении
        assertThrows(InvalidInputException.class, () -> checker.isPalindrome(1534236469));
    }
}
