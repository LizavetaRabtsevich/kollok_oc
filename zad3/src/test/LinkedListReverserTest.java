package test;

import main.InvalidListException;
import main.LinkedListReverser;
import main.ListNode;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class LinkedListReverserTest {

    private final LinkedListReverser reverser = new LinkedListReverser();

    private ListNode createList(int... values) {
        if (values.length == 0) return null;
        ListNode head = new ListNode(values[0]);
        ListNode current = head;
        for (int i = 1; i < values.length; i++) {
            current.next = new ListNode(values[i]);
            current = current.next;
        }
        return head;
    }

    private int[] toArray(ListNode head) {
        int count = 0;
        ListNode temp = head;
        while (temp != null) {
            count++;
            temp = temp.next;
        }

        int[] result = new int[count];
        temp = head;
        for (int i = 0; i < count; i++) {
            result[i] = temp.value;
            temp = temp.next;
        }
        return result;
    }

    @Test
    void testReverseNormalList() throws InvalidListException {
        ListNode head = createList(1, 2, 3, 4);
        ListNode reversed = reverser.reverse(head);
        assertArrayEquals(new int[]{4, 3, 2, 1}, toArray(reversed));
    }

    @Test
    void testReverseSingleElement() throws InvalidListException {
        ListNode head = createList(42);
        ListNode reversed = reverser.reverse(head);
        assertArrayEquals(new int[]{42}, toArray(reversed));
    }

    @Test
    void testReverseEmptyListThrowsException() {
        assertThrows(InvalidListException.class, () -> reverser.reverse(null));
    }
}
