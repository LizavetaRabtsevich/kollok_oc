package main;

import java.util.Scanner;
import java.util.logging.Level;
import java.util.logging.Logger;


public class Main {
    private static final Logger LOGGER = Logger.getLogger(Main.class.getName());

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        PalindromeChecker checker = new PalindromeChecker();

        System.out.print("Введите натуральное число: ");

        try {
            if (!scanner.hasNextLong()) {
                System.err.println("Ошибка: введено не число.");
                return;
            }

            long input = scanner.nextLong();

            if (input > Integer.MAX_VALUE || input < Integer.MIN_VALUE) {
                System.err.println("Ошибка: число выходит за пределы диапазона int.");
                return;
            }

            int number = (int) input;

            boolean result = checker.isPalindrome(number);
            System.out.printf("Число %d %s палиндромом.%n",
                    number, result ? "является" : "не является");

        } catch (InvalidInputException e) {
            LOGGER.log(Level.WARNING, "Ошибка входных данных: " + e.getMessage(), e);
            System.err.println("Ошибка: " + e.getMessage());
        } catch (Exception e) {
            LOGGER.log(Level.SEVERE, "Непредвиденная ошибка", e);
            System.err.println("Произошла непредвиденная ошибка: " + e.getMessage());
        } finally {
            scanner.close();
        }
    }
}
