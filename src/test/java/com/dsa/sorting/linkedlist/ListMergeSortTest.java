package com.dsa.sorting.linkedlist;

import com.dsa.sorting.linkedlist.types.ListNode;
import org.junit.jupiter.api.Test;
import util.TestUtils;

import static org.junit.jupiter.api.Assertions.*;

class ListMergeSortTest {

    private final ListMergeSort mergeSort = new ListMergeSort();

    @Test
    void shouldSortArray() {
        //given an unsorted linked list
        ListNode unordered = TestUtils.UNORDERED_LIST;

        //when calling sort
        ListNode output = mergeSort.sort(unordered);

        //then should have sorted linked list
        ListNode expected = TestUtils.ORDERED_LIST;
        assertEquals(expected.toString(), output.toString());
    }
}