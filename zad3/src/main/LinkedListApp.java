package main;

public class LinkedListApp {
    public static void main(String[] args) {
        try {
            ListNode head = new ListNode(1);
            head.next = new ListNode(2);
            head.next.next = new ListNode(3);
            head.next.next.next = new ListNode(4);

            System.out.println("Исходный список:");
            printList(head);

            LinkedListReverser reverser = new LinkedListReverser();
            ListNode reversed = reverser.reverse(head);

            System.out.println("После реверса:");
            printList(reversed);

        } catch (InvalidListException e) {
            System.err.println("Ошибка: " + e.getMessage());
        }
    }

    private static void printList(ListNode head) {
        ListNode current = head;
        while (current != null) {
            System.out.print(current.value);
            if (current.next != null) System.out.print(" -> ");
            current = current.next;
        }
        System.out.println();
    }
}
