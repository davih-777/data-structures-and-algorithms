package com.dsa.sorting.array;

import java.util.Arrays;

public class MergeSort {

    public void sort(int[] arr){
        if(arr.length > 1) {
            int mid = arr.length / 2;
            int[] left = Arrays.copyOfRange(arr, 0, mid);
            int[] right = Arrays.copyOfRange(arr, mid, arr.length);

            sort(left);
            sort(right);

            merge(arr, left, right);
        }
    }

    public void merge(int[] arr, int[] left, int[] right) {
        int i = 0, l = 0, r = 0;

        while(l < left.length && r < right.length) {
            if(left[l] < right[r]){
                arr[i] = left[l];
                l++;
            } else {
                arr[i] = right[r];
                r++;
            }
            i++;
        }

        while(l < left.length){
            arr[i] = left[l];
            i++;
            l++;
        }

        while(r < right.length){
            arr[i] = right[r];
            i++;
            r++;
        }
    }
}
