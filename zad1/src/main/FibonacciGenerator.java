package main;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.logging.Logger;


public class FibonacciGenerator {
    private static final Logger LOGGER = Logger.getLogger(FibonacciGenerator.class.getName());

    public List<Long> generate(int n) throws InvalidInputException {
        if (n <= 0) {
            LOGGER.severe("Ошибка: n должно быть натуральным числом (> 0)");
            throw new InvalidInputException("n должно быть натуральным числом (> 0)");
        }

        if (n > 93) {
            LOGGER.warning("Ограничение: n > 93 приведет к переполнению типа long");
            throw new InvalidInputException("n не должно превышать 93 (ограничение long)");
        }

        List<Long> result = new ArrayList<>(n);

        if (n >= 1) result.add(0L);
        if (n >= 2) result.add(1L);

        for (int i = 2; i < n; i++) {
            long next = result.get(i - 1) + result.get(i - 2);
            result.add(next);
        }

        LOGGER.info("Успешно сгенерировано " + n + " чисел Фибоначчи.");
        return Collections.unmodifiableList(result);
    }
}
