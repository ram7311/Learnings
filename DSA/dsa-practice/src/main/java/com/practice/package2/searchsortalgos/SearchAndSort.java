package com.practice.package2.searchsortalgos;

import java.util.Arrays;

// this explanation available on notes
public class SearchAndSort {
    static int[] a = {2, 4, 7, 8, 10, 1, 3, 5, 9, 12};
    static int[] b = {4,6,2,5,7,9,1,3};

    public static void main(String[] args) {

        int[] input1 = {1, 3, 6, 8, 10, 22, 60};
        System.out.println("binarySearch ---output--> " + binarySearch(input1, 2));

        int[] input2 = {4, 600, 100, 5, 3, 1, 8};
        selectionSort(input2);
        System.out.println("selectionSort ---output--> " + Arrays.toString(input2));

        int[] input3 = {13, 24, 16, 9, 52};
        BubbleSort(input3);
        System.out.println("BubbleSort ---output--> " + Arrays.toString(input3));

        int[] input4 = {14, 9, 15, 12, 6, 8, 13};
        insertionSort(input4);
        System.out.println("insertionSort ---output--> " + Arrays.toString(input4));

        mergeSort(0, a.length - 1);
        System.out.println("mergeSort ---output--> " + Arrays.toString(a));

        quickSort(0,b.length-1);
        System.out.println("quickSort ---output--> " + Arrays.toString(b));


    }

    // 1,3,6,8,10,22,60
    static boolean binarySearch(int[] in, int key) {

        int left = 0, right = in.length - 1, mid = 0;
        while (left <= right) {
            mid = left + (right - left) / 2;
            System.out.println(mid);
            if (in[mid] == key)
                return true;
            if (key > in[mid])
                left = mid + 1;
            else
                right = mid - 1;
        }

        return false;
    }


    static void selectionSort(int[] in) {

        int min = 0;
        for (int i = 0; i < in.length - 1; i++) {
            min = i;
            for (int j = i; j < in.length; j++) {
                if (in[j] < in[min]) {
                    min = j;
                }
            }
            int temp = in[i];
            in[i] = in[min];
            in[min] = temp;
        }
    }

    // 13,24,16,9,52 , Best TC O(n) its input is already sorted, worst O(n²)
    static void BubbleSort(int[] in) {
        int temp = 0;
        for (int i = in.length - 1; i >= 0; i--) {
            int didSwap = 0;
            for (int j = 0; j < i - 1; j++) {
                if (in[j + 1] < in[j]) { // if > means descending order
                    temp = in[j];
                    in[j] = in[j + 1];
                    in[j + 1] = temp;
                    didSwap = 1;
                }
            }
            if (didSwap == 0) { //optimised, if no swapped means its already swapped
                break;
            }
        }
    }

    // Best TC O(n) its input is already sorted, worst O(n²)
    static void insertionSort(int[] in) {

        int temp = 0;
        for (int i = 1; i <= in.length - 1; i++) {
            for (int j = i; j > 0; j--) {
                if (in[j] < in[j - 1]) {
                    temp = in[j];
                    in[j] = in[j - 1];
                    in[j - 1] = temp;
                }
            }
        }
    }

    // Best TC O(n) its input is already sorted, worst O(n²)
    // a: 2 4 7 8 10
    // b: 1 3 5 9 12
    // out : 1 2 3 4 5 7 8 9 10
    // This is modified solution of merge two sorted array , what single array has two sorted elements
    // a :  2 4 7 8 10 1 3 5 9 12
    // still don't understand refer the book
    static void merge(int l, int mid, int r) {

        int[] out = new int[a.length];

        int i = l;
        int j = mid + 1;
        int o = l;
        // ❌ ISSUE 1 FIX:
        // Output index must start from 'l', not 0

        while (i <= mid && j <= r) {
            if (a[i] < a[j]) {
                out[o++] = a[i++];
            } else {
                out[o++] = a[j++];
            }
        }

        // ❌ ISSUE 2 FIX:
        // i++ already happens in loop header, don't increment again
        while (i <= mid) {
            out[o++] = a[i++];
        }

        while (j <= r) {
            out[o++] = a[j++];
        }

        // ❌ ISSUE 3 FIX:
        // You must copy merged values back to original array
        for (int k = l; k <= r; k++) {
            a[k] = out[k];
        }
    }

    static void mergeSort(int l, int r) {
        if (l < r) {
            int mid = (l + r) / 2;
            mergeSort(l, mid);
            mergeSort(mid + 1, r);
            merge(l, mid, r);
        }
    }


    static void quickSort(int l, int h) {
        if (l < h) {
            int partition = quick(l,h);
            quickSort(l,partition-1);
            quickSort(partition+1,h);
        }
    }

    static int quick(int l, int h) {
        int pivot = b[l];
        int i,j;
        i=l;
        j=h;

        while(i < j) {
            while (i < h && b[i] <= pivot) {//here <= because if same value like pivot exists(4,4) then i wanna keep it left side that's why <= here down > only
                i++;
            }
            while (j > l && b[j] > pivot ) {
                j--;
            }
            if(i<j)
                swap(i, j);
        }
        swap(l,j);// swap pivot, j
        return j;
    }

    static void swap(int i,int j){
        int temp = b[i];
        b[i] = b[j];
        b[j] = temp;
    }
}
