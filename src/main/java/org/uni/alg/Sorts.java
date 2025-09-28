package org.uni.alg;

public class Sorts {
    // merge sort
    public static void mergeSort(int[] a, Metrics m) {
        int[] aux = new int[a.length];
        m.allocations++;
        mergeSortRec(a, aux, 0, a.length - 1, m, 32);
    }
    private static void mergeSortRec(int[] a, int[] aux, int lo, int hi, Metrics m, int cutoff) {
        if (hi - lo + 1 <= cutoff) {
            insertionSort(a, lo, hi, m);
            return;
        }
        m.enter();
        int mid = lo + (hi - lo) / 2;
        mergeSortRec(a, aux, lo, mid, m, cutoff);
        mergeSortRec(a, aux, mid + 1, hi, m, cutoff);
        merge(a, aux, lo, mid, hi, m);
        m.exit();
    }
    private static void merge(int[] a, int[] aux, int lo, int mid, int hi, Metrics m) {
        int i = lo, j = mid + 1, k = lo;
        while (i <= mid || j <= hi) {
            if (i > mid) aux[k++] = a[j++];
            else if (j > hi) aux[k++] = a[i++];
            else {
                m.comparisons++;
                if (a[i] <= a[j]) aux[k++] = a[i++];
                else aux[k++] = a[j++];
            }
        }
        System.arraycopy(aux, lo, a, lo, hi - lo + 1);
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

    // quick sort
    public static void quickSort(int[] a, Metrics m) {
        quickSortRec(a, 0, a.length - 1, m);
    }
    private static void quickSortRec(int[] a, int lo, int hi, Metrics m) {
        while (lo < hi) {
            m.enter();
            int p = partition(a, lo, hi, m);
            if (p - lo < hi - p) {
                quickSortRec(a, lo, p - 1, m);
                lo = p + 1;
            } else {
                quickSortRec(a, p + 1, hi, m);
                hi = p - 1;
            }
            m.exit();
        }
    }
    private static int partition(int[] a, int lo, int hi, Metrics m) {
        int pivotIndex = lo + (int)(Math.random() * (hi - lo + 1));
        swap(a, pivotIndex, hi);
        int pivot = a[hi];
        int i = lo;
        for (int j = lo; j < hi; j++) {
            m.comparisons++;
            if (a[j] <= pivot) {
                swap(a, i, j);
                i++;
            }
        }
        swap(a, i, hi);
        return i;
    }
    private static void swap(int[] a, int i, int j) {
        int tmp = a[i];
        a[i] = a[j];
        a[j] = tmp;
    }



}

