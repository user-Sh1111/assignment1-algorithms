package org.uni.alg;

public class DeterministicSelect {

    public static int select(int[] arr, int k, Metrics m) {
        if (k < 0 || k >= arr.length) {
            throw new IllegalArgumentException("k is out of bounds");
        }
        return selectRec(arr, 0, arr.length - 1, k, m);
    }

    private static int selectRec(int[] arr, int lo, int hi, int k, Metrics m) {
        while (true) {
            if (lo == hi) return arr[lo];

            int pivotIndex = medianOfMedians(arr, lo, hi, m);
            pivotIndex = partition(arr, lo, hi, pivotIndex, m);

            if (k == pivotIndex) {
                return arr[k];
            } else if (k < pivotIndex) {
                hi = pivotIndex - 1; // left part
            } else {
                lo = pivotIndex + 1; // right part
            }
        }
    }

    private static int partition(int[] arr, int lo, int hi, int pivotIndex, Metrics m) {
        int pivotValue = arr[pivotIndex];
        swap(arr, pivotIndex, hi);
        int storeIndex = lo;
        for (int i = lo; i < hi; i++) {
            m.comparisons++;
            if (arr[i] < pivotValue) {
                swap(arr, storeIndex, i);
                storeIndex++;
            }
        }
        swap(arr, storeIndex, hi);
        return storeIndex;
    }

    private static int medianOfMedians(int[] arr, int lo, int hi, Metrics m) {
        int n = hi - lo + 1;
        if (n <= 5) {
            insertionSort(arr, lo, hi, m);
            return lo + n / 2;
        }

        int numMedians = (int) Math.ceil(n / 5.0);
        for (int i = 0; i < numMedians; i++) {
            int subLo = lo + i * 5;
            int subHi = Math.min(subLo + 4, hi);
            insertionSort(arr, subLo, subHi, m);
            int median = subLo + (subHi - subLo) / 2;
            swap(arr, lo + i, median);
        }

        return medianOfMedians(arr, lo, lo + numMedians - 1, m);
    }

    private static void insertionSort(int[] a, int lo, int hi, Metrics m) {
        for (int i = lo + 1; i <= hi; i++) {
            int key = a[i];
            int j = i - 1;
            while (j >= lo) {
                m.comparisons++;
                if (a[j] > key) {
                    a[j + 1] = a[j];
                    j--;
                } else break;
            }
            a[j + 1] = key;
        }
    }

    private static void swap(int[] arr, int i, int j) {
        int tmp = arr[i];
        arr[i] = arr[j];
        arr[j] = tmp;
    }
}
