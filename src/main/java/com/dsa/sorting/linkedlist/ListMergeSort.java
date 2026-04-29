package com.dsa.sorting.linkedlist;

import com.dsa.sorting.linkedlist.types.ListNode;

public class ListMergeSort {

    public ListNode sort(ListNode head) {
        if(head == null || head.getNext() == null){
            return head;
        }

        ListNode middle = getMiddle(head);
        ListNode afterMiddle = middle.getNext();
        middle.setNext(null);

        ListNode left = sort(head);
        ListNode right = sort(afterMiddle);

        return merge(left, right);
    }

    private ListNode getMiddle(ListNode head){
        ListNode slow = head, fast = head.getNext();

        while (fast != null && fast.getNext() != null) {
            slow = slow.getNext();
            fast = fast.getNext().getNext();
        }

        return slow;
    }

    private ListNode merge(ListNode list1, ListNode list2) {
        ListNode head = new ListNode();
        ListNode tail = head;

        while(list1 != null && list2 != null) {
            if(list1.getVal() < list2.getVal()){
                tail.setNext(list1);
                list1 = list1.getNext();
            } else {
                tail.setNext(list2);
                list2 = list2.getNext();
            }
            tail = tail.getNext();
        }

        if(list1 != null) {
            tail.setNext(list1);
        } else {
            tail.setNext(list2);
        }

        return head.getNext();
    }
}
