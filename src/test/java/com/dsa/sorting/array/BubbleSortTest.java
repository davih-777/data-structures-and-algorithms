package com.dsa.sorting.array;

import org.junit.jupiter.api.Test;
import util.TestUtils;

import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.*;

public class BubbleSortTest {

    private final BubbleSort bubbleSort = new BubbleSort();

    @Test
    void shouldSortArray() {
        //given an unsorted array
        int[] arr = TestUtils.UNSORTED_ARRAY;

        //when calling sort
        bubbleSort.sort(arr);

        //then should have sorted array
        int[] expected = TestUtils.SORTED_ARRAY;
        assertEquals(Arrays.toString(expected), Arrays.toString(arr));
    }
}
