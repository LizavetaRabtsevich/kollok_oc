package main;

import java.util.Scanner;
import java.util.logging.Level;
import java.util.logging.Logger;

public class Main {
    private static final Logger LOGGER = Logger.getLogger(LinkedListApp.class.getName());

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        LinkedListReverser reverser = new LinkedListReverser();

        try {
            System.out.print("Введите количество элементов списка: ");
            if (!scanner.hasNextInt()) {
                System.err.println("Ошибка: введено не число.");
                return;
            }

            int n = scanner.nextInt();
            if (n <= 0) {
                System.err.println("Ошибка: размер списка должен быть положительным.");
                return;
            }

            System.out.println("Введите " + n + " целых чисел:");
            ListNode head = null;
            ListNode tail = null;

            for (int i = 0; i < n; i++) {
                if (!scanner.hasNextInt()) {
                    System.err.println("Ошибка: введено не число. Программа завершена.");
                    return;
                }
                int value = scanner.nextInt();
                ListNode node = new ListNode(value);
                if (head == null) {
                    head = node;
                    tail = node;
                } else {
                    tail.next = node;
                    tail = node;
                }
            }

            System.out.println("\nИсходный список:");
            printList(head);

            ListNode reversed = reverser.reverse(head);

            System.out.println("\nСписок после реверса:");
            printList(reversed);

        } catch (InvalidListException e) {
            LOGGER.log(Level.WARNING, "Ошибка входных данных: " + e.getMessage(), e);
            System.err.println("Ошибка: " + e.getMessage());
        } catch (Exception e) {
            LOGGER.log(Level.SEVERE, "Непредвиденная ошибка", e);
            System.err.println("Произошла непредвиденная ошибка: " + e.getMessage());
        } finally {
            scanner.close();
        }
    }

    private static void printList(ListNode head) {
        if (head == null) {
            System.out.println("(пустой список)");
            return;
        }

        ListNode current = head;
        while (current != null) {
            System.out.print(current.value);
            if (current.next != null) System.out.print(" -> ");
            current = current.next;
        }
        System.out.println();
    }
}
