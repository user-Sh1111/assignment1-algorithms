package org.uni.alg;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.Random;

public class SortsTest {
    // merge sort testing
    @Test
    public void testMergeSortRandom() {
        int n = 1000;
        int[] arr = new Random().ints(n, 0, 10000).toArray();
        Metrics m = new Metrics();
        Sorts.mergeSort(arr, m);

        for (int i = 1; i < n; i++) {
            assertTrue(arr[i - 1] <= arr[i]);
        }
    }

    // quick sort testing
    @Test
    public void testQuickSortRandom() {
        int n = 1000;
        int[] arr = new Random().ints(n, 0, 10000).toArray();
        Metrics m = new Metrics();
        Sorts.quickSort(arr, m);

        for (int i = 1; i < n; i++) {
            assertTrue(arr[i - 1] <= arr[i]);
        }
    }
}
