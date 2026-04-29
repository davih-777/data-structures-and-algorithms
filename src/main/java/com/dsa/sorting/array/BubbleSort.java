package com.dsa.sorting.array;

public class BubbleSort {

    public void sort(int[] arr) {
        int len = arr.length;

        for(int i = 0; i < len; i++) {
            boolean sorted = true;
            for(int j = 0; j < len - 1; j++) {
                if(arr[j] > arr[j + 1]){
                    sorted = false;
                    int temp = arr[j];
                    arr[j] = arr[j+1];
                    arr[j+1] = temp;
                }
            }
            if(sorted) return;
        }
    }
}
