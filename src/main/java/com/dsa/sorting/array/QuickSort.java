package com.dsa.sorting.array;

public class QuickSort {

    public void sort(int[] arr, int left, int right) {
        if(left < right) {
            int pivot = partition(arr, left, right);

            sort(arr, left, pivot - 1);
            sort(arr, pivot + 1, right);
        }
    }

    private int partition(int[] arr, int left, int right) {
        int pivot = arr[right];

        int i = left - 1;
        while(left < right){
            if(arr[left] < pivot){
                i++;
                int temp = arr[i];
                arr[i] = arr[left];
                arr[left] = temp;
            }
            left++;
        }
        int temp = arr[i + 1];
        arr[i + 1] = pivot;
        arr[right] = temp;

        return i + 1;
    }
}
