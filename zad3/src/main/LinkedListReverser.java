package main;

import java.util.logging.Logger;

public class LinkedListReverser {
    private static final Logger LOGGER = Logger.getLogger(LinkedListReverser.class.getName());

    public ListNode reverse(ListNode head) throws InvalidListException {
        if (head == null) {
            LOGGER.warning("Попытка реверса пустого списка");
            throw new InvalidListException("Список не может быть пустым");
        }

        ListNode prev = null;
        ListNode current = head;

        while (current != null) {
            ListNode next = current.next;
            current.next = prev;
            prev = current;
            current = next;
        }

        LOGGER.info("Список успешно реверсирован");
        return prev;
    }
}
