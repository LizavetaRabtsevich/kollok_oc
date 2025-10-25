package main;

import java.util.List;
import java.util.Scanner;
import java.util.logging.Level;
import java.util.logging.Logger;

public class Main {
    private static final Logger LOGGER = Logger.getLogger(Main.class.getName());

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        FibonacciGenerator generator = new FibonacciGenerator();

        System.out.print("Введите натуральное число n (количество чисел Фибоначчи): ");

        try {
            if (!scanner.hasNextInt()) {
                System.err.println("Ошибка: введено не число.");
                return;
            }

            int n = scanner.nextInt();

            List<Long> fibonacciNumbers = generator.generate(n);

            System.out.println("Первые " + n + " чисел Фибоначчи:");
            System.out.println(fibonacciNumbers);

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
