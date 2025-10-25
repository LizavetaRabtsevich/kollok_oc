package main;

import java.util.logging.Logger;

public class PalindromeChecker {
    private static final Logger LOGGER = Logger.getLogger(PalindromeChecker.class.getName());

    public boolean isPalindrome(int number) throws InvalidInputException {
        if (number < 0) {
            LOGGER.warning("Введено отрицательное число: " + number);
            throw new InvalidInputException("Отрицательные числа не поддерживаются.");
        }

        int original = number;
        int reversed = 0;

        while (number != 0) {
            int digit = number % 10;

            if (reversed > (Integer.MAX_VALUE - digit) / 10) {
                LOGGER.severe("Переполнение при обращении числа.");
                throw new InvalidInputException("Переполнение при обращении числа.");
            }

            reversed = reversed * 10 + digit;
            number /= 10;
        }

        boolean isPalindrome = original == reversed;
        LOGGER.info(String.format("Число %d %s палиндромом", original, isPalindrome ? "является" : "не является"));
        return isPalindrome;
    }
}
