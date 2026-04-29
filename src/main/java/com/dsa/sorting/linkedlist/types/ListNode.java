package com.dsa.sorting.linkedlist.types;

import java.util.ArrayList;
import java.util.List;

public class ListNode {
    int val;
    ListNode next;

    public ListNode() {
    }

    public ListNode(int val) {
        this.val = val;
    }

    public ListNode(int val, ListNode next) {
        this.val = val;
        this.next = next;
    }

    public int getVal() {
        return this.val;
    }

    public void setVal(int val) {
        this.val = val;
    }

    public ListNode getNext() {
        return this.next;
    }

    public void setNext(ListNode next) {
        this.next = next;
    }

    @Override
    public String toString(){
        List<Integer> nodes = new ArrayList<>();
        ListNode that = this;
        while(that != null) {
            nodes.add(that.val);
            that = that.next;
        }
        return nodes.toString();
    }
}
