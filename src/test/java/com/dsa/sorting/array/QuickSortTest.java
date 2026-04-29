package com.dsa.sorting.array;

import org.junit.jupiter.api.Test;
import util.TestUtils;

import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.*;

class QuickSortTest {

    private final QuickSort quickSort = new QuickSort();

    @Test
    void shouldSortArray() {
        //given an unsorted array
        int[] arr = TestUtils.UNSORTED_ARRAY;

        //when calling sort
        quickSort.sort(arr, 0, arr.length - 1);

        //then should have sorted array
        int[] expected = TestUtils.SORTED_ARRAY;
        assertEquals(Arrays.toString(expected), Arrays.toString(arr));
    }
}