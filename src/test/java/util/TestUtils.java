package util;

import com.dsa.sorting.linkedlist.types.ListNode;

public class TestUtils {
    public static int[] UNSORTED_ARRAY = {42, 17, 88, 3, 56, 91, 24, 73, 10, 65, 38, 99, 5, 82, 14, 51, 29, 47, 6, 94, 22, 61, 77, 13, 40, 85, 33, 58, 2, 70, 19, 44, 96, 8, 53, 31, 68, 11, 80, 26, 63, 37, 75, 4, 49, 92, 15, 59, 21, 84, 35, 66, 1, 71, 18, 43, 97, 9, 54, 30, 69, 12, 81, 25, 62, 36, 74, 7, 50, 93, 16, 60, 23, 83, 34, 67, 100, 72, 20, 45, 95, 27, 52, 79, 32, 64, 41, 76, 28, 57, 46, 89, 48, 86, 39, 78, 55, 90, 87, 98};
    public static int[] SORTED_ARRAY = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 42, 43, 44, 45, 46, 47, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, 62, 63, 64, 65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 91, 92, 93, 94, 95, 96, 97, 98, 99, 100};

    public static ListNode UNORDERED_LIST = createUnorderedList(UNSORTED_ARRAY);
    public static ListNode ORDERED_LIST = createUnorderedList(SORTED_ARRAY);

    private static ListNode createUnorderedList(int[] vals) {
        ListNode dummy = new ListNode(0);
        ListNode current = dummy;

        for (int val : vals) {
            current.setNext(new ListNode(val));
            current = current.getNext();
        }

        return dummy.getNext();
    }
}
